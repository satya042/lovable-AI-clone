package com.project.lovableClone.service.impl;

import com.project.lovableClone.entity.Project;
import com.project.lovableClone.entity.ProjectFile;
import com.project.lovableClone.exception.ResourceNotFoundException;
import com.project.lovableClone.repository.ProjectFileRepository;
import com.project.lovableClone.repository.ProjectRepository;
import com.project.lovableClone.service.ProjectTemplateService;
import io.minio.*;
import io.minio.messages.Item;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.CopyObjectRequest;
import software.amazon.awssdk.services.s3.model.ListObjectsV2Request;
import software.amazon.awssdk.services.s3.model.ListObjectsV2Response;
import software.amazon.awssdk.services.s3.model.S3Object;
import software.amazon.awssdk.services.s3.paginators.ListObjectsV2Iterable;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
@Slf4j
public class ProjectTemplateServiceImpl implements ProjectTemplateService {

    private final MinioClient minioClient;
    private final S3Client s3Client;
    private final ProjectFileRepository projectFileRepository;
    private final ProjectRepository projectRepository;

    private static final String TEMPLATE_BUCKET = "starter-projects";
    private static final String TARGET_BUCKET = "projects";
    private static final String TEMPLATE_NAME = "react-vite-tailwind-daisyui-starter";

    @Override
    public void initializeProjectFromTemplate(Long projectId) {
        Project project = projectRepository.findById(projectId).orElseThrow(
                () -> new ResourceNotFoundException("Project", projectId.toString()));

        try {
            List<ProjectFile> filesToSave = new ArrayList<>();

            //1. List objects from the template bucket
            ListObjectsV2Iterable listRequest =s3Client.listObjectsV2Paginator(
                    ListObjectsV2Request.builder()
                            .bucket(TEMPLATE_BUCKET)
                            .prefix(TEMPLATE_NAME + "/")
                            .build());


            // 2. Iterate through every object
            for (ListObjectsV2Response page : listRequest) {
                for (S3Object object : page.contents()) {
                    String sourceKey = object.key();

                     //Skip folder placeholder objects if present
                    if (sourceKey.endsWith("/")) {
                        continue;
                    }

                    String cleanPath = sourceKey.substring(TEMPLATE_NAME.length() + 1);
                    String destKey = projectId + "/" + cleanPath;

                    s3Client.copyObject(CopyObjectRequest.builder()
                                    .sourceBucket(TEMPLATE_BUCKET)
                                    .sourceKey(sourceKey)
                                    .destinationBucket(TARGET_BUCKET)
                                    .destinationKey(destKey)
                                    .build());

                    log.info("Copied template object: {} -> {}", sourceKey, destKey);

                    // Create database metadata
                    LocalDateTime now = LocalDateTime.now();

                    ProjectFile projectFile =
                            ProjectFile.builder()
                                    .project(project)
                                    .path(cleanPath)
                                    .minioObjectKey(destKey)
                                    .createdAt(now)
                                    .updatedAt(now)
                                    .build();

                    filesToSave.add(projectFile);
                }
            }
            projectFileRepository.saveAll(filesToSave);
            log.info("Project {} initialized from template. Files copied: {}", projectId, filesToSave.size());
        } catch (Exception e) {
            log.error("Failed to initialize project {} from template", projectId, e);
            throw new RuntimeException("Failed to initialize project from template", e);
        }
    }

    //Deprecated
    public void initializeProjectFromTemplateV2(Long projectId) {
        Project project = projectRepository.findById(projectId).orElseThrow(
                () -> new ResourceNotFoundException("Project", projectId.toString()));

        try {
            Iterable<Result<Item>> results = minioClient.listObjects(
                    ListObjectsArgs.builder()
                            .bucket(TEMPLATE_BUCKET)
                            .prefix(TEMPLATE_NAME + "/")
                            .recursive(true)
                            .build()
            );

            List<ProjectFile> filesToSave = new ArrayList<>(); // for metadata in postgres db

            for (Result<Item> result : results) {
                Item item = result.get();
                String sourceKey = item.objectName();

                String cleanPath = sourceKey.replaceFirst(TEMPLATE_NAME + "/", "");
                String destKey = projectId + "/" + cleanPath;

                minioClient.copyObject(
                        CopyObjectArgs.builder()
                                .bucket(TARGET_BUCKET)
                                .object(destKey)
                                .source(
                                        CopySource.builder()
                                                .bucket(TEMPLATE_BUCKET)
                                                .object(sourceKey)
                                                .build()
                                )
                                .build()
                );

                ProjectFile pf = ProjectFile.builder()
                        .project(project)
                        .path(cleanPath)
                        .minioObjectKey(destKey)
                        .createdAt(LocalDateTime.now())
                        .updatedAt(LocalDateTime.now())
                        .build();

                filesToSave.add(pf);
            }

            projectFileRepository.saveAll(filesToSave);

        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize project from template", e);
        }
    }
}
