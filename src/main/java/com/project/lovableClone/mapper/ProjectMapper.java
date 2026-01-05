package com.project.lovableClone.mapper;

import com.project.lovableClone.dto.project.ProjectResponse;
import com.project.lovableClone.dto.project.ProjectSummaryResponse;
import com.project.lovableClone.entity.Project;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectMapper {
    ProjectResponse toProjectResponse(Project project);
    ProjectSummaryResponse toProjectSummaryResponse(Project project);
    List<ProjectSummaryResponse> toListOfProjectSummaryResponse(List<Project> projects);
}
