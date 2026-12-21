package com.project.lovableClone.service.impl;

import com.project.lovableClone.dto.project.ProjectRequest;
import com.project.lovableClone.dto.project.ProjectResponse;
import com.project.lovableClone.dto.project.ProjectSummaryResponse;
import com.project.lovableClone.entity.Project;
import com.project.lovableClone.entity.ProjectMember;
import com.project.lovableClone.entity.ProjectMemberId;
import com.project.lovableClone.entity.User;
import com.project.lovableClone.entity.enums.ProjectRole;
import com.project.lovableClone.exception.BadRequestException;
import com.project.lovableClone.exception.ResourceNotFoundException;
import com.project.lovableClone.mapper.ProjectMapper;
import com.project.lovableClone.repository.ProjectMemberRepository;
import com.project.lovableClone.repository.ProjectRepository;
import com.project.lovableClone.repository.UserRepository;
import com.project.lovableClone.security.AuthUtil;
import com.project.lovableClone.service.ProjectService;
import com.project.lovableClone.service.ProjectTemplateService;
import com.project.lovableClone.service.SubscriptionService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final ProjectMapper projectMapper;
    private final ProjectMemberRepository projectMemberRepository;
    private final SubscriptionService subscriptionService;
    private final ProjectTemplateService projectTemplateService;
    private final AuthUtil authUtil;

    @Override
    public List<ProjectSummaryResponse> getUserProjects() {
        Long userId = authUtil.getCurrentUserId();
//        return  projectRepository.findAllAccessibleByUser(userId)
//                .stream()
//                .map(projectMapper::toProjectSummaryResponse)
//                .collect(Collectors.toList());
        // OR
        List<Project> projects = projectRepository.findAllAccessibleByUser(userId);
        return projectMapper.toListOfProjectSummaryResponse(projects);
    }

    @Override
    @PreAuthorize("@security.canViewProject(#projectId)")
    public ProjectResponse getUserProjectById(Long id) {
        Long userId = authUtil.getCurrentUserId();
        Project project = getAccessibleProjectById(id, userId);
        return projectMapper.toProjectResponse(project);
    }

    @Override
    public ProjectResponse createProject(ProjectRequest request) {

        if(!subscriptionService.canCreateNewProject()) {
            throw new BadRequestException("User cannot create a New project with current Plan, Upgrade plan now.");
        }

        Long userId = authUtil.getCurrentUserId();
//      User owner = userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("user not found with username: " + userId));
        User owner = userRepository.getReferenceById(userId);
        Project project = Project.builder().name(request.name()).isPublic(false).build();
        project = projectRepository.save(project);

        ProjectMemberId projectMemberId = new ProjectMemberId(project.getId(), owner.getId());
        ProjectMember projectMember = ProjectMember.builder()
                .projectRole(ProjectRole.OWNER)
                .user(owner)
                .acceptedAt(LocalDateTime.now())
                .invitedAt(LocalDateTime.now())
                .project(project)
                .id(projectMemberId)
                .build();

        projectMemberRepository.save(projectMember);
        projectTemplateService.initializeProjectFromTemplate(project.getId());
        return projectMapper.toProjectResponse(project);
    }

    @Override
    @PreAuthorize("@security.canEditProject(#projectId)")
    public ProjectResponse updateProject(Long id, ProjectRequest request) {
        Long userId = authUtil.getCurrentUserId();
        Project project = getAccessibleProjectById(id, userId);
//        if(project.getOwner().getId().equals(userId)){
//            throw new RuntimeException("You are not allowed to update");
//        }
//        TODO:need to add feature usiing spring security,that only owner can update

        project.setName(request.name());
        project = projectRepository.save(project);
        return projectMapper.toProjectResponse(project);
    }

    @Override
    @PreAuthorize("@security.canDeleteProject(#projectId)")
    public void softDelete(Long id) {
        Long userId = authUtil.getCurrentUserId();
        Project project = getAccessibleProjectById(id, userId);
//        if(project.getOwner().getId().equals(userId)){
//            throw new RuntimeException("You are not allowed to delete");
//        }
//        TODO:need to add feature usiing spring security,that only owner can delete
        project.setDeletedAt(LocalDateTime.now());
        projectRepository.save(project);
    }

    private Project getAccessibleProjectById(Long projectId, Long userId){
        return projectRepository.findAccessibleProjectById(projectId, userId).orElseThrow(() -> new ResourceNotFoundException("Project not with id: ", projectId.toString()));
    }
}
