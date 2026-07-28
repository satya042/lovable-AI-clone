package com.project.lovableClone.service.impl;

import com.project.lovableClone.dto.project.FileContentResponse;
import com.project.lovableClone.dto.project.FileNode;
import com.project.lovableClone.service.ProjectFileService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class ProjectFileServiceImpl implements ProjectFileService {
    @Override
    public List<FileNode> getFileTree(Long projectId, Long userId) {
        return List.of();
    }

    @Override
    public FileContentResponse getFileContent(Long projectId, String path, Long userId) {
        return null;
    }

    @Override
    public void saveFile(Long projectId, String filePath, String fileContent) {
        log.info("Saving file: {}", filePath);
        //Save the file Metadata in postgres
        //Save the content inside minio
    }
}
