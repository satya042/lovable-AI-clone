package com.project.lovableClone.service;

import com.project.lovableClone.dto.project.ProjectRequest;
import com.project.lovableClone.dto.project.ProjectResponse;
import com.project.lovableClone.dto.project.ProjectSummaryResponse;

import java.util.List;

public interface ProjectService {
    List<ProjectSummaryResponse> getUserProjects();

    ProjectResponse getUserProjectById(Long id);

    ProjectResponse createProject(ProjectRequest request);

    ProjectResponse updateProject(Long id, ProjectRequest request);

    void softDelete(Long id);
}
