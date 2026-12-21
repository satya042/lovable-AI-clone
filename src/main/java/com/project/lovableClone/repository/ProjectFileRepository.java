package com.project.lovableClone.repository;

import com.project.lovableClone.entity.ProjectFile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProjectFileRepository extends JpaRepository<ProjectFile, Long> {
    Optional<ProjectFile> findByProjectIdAndPath(Long projectId, String cleanFilePath);

    List<ProjectFile> findByProjectId(Long projectId);
}
