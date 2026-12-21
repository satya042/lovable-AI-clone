package com.project.lovableClone.service.impl;

import com.project.lovableClone.dto.project.FileContentResponse;
import com.project.lovableClone.dto.project.FileNode;
import com.project.lovableClone.entity.Project;
import com.project.lovableClone.entity.ProjectFile;
import com.project.lovableClone.exception.ResourceNotFoundException;
import com.project.lovableClone.mapper.ProjectFileMapper;
import com.project.lovableClone.repository.ProjectFileRepository;
import com.project.lovableClone.repository.ProjectRepository;
import com.project.lovableClone.service.ProjectFileService;
import io.minio.GetObjectArgs;
import io.minio.MinioClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.core.ResponseInputStream;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectResponse;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProjectFileServiceImpl implements ProjectFileService {

    private final ProjectRepository projectRepository;
    private final ProjectFileRepository projectFileRepository;
    private final MinioClient minioClient;
    private final S3Client s3Client;
    private final ProjectFileMapper projectFileMapper;

    @Value("${storage.rustfs.bucket}")
    private String projectBucket;

    private static final String BUCKET_NAME = "projects";

    @Override
    public List<FileNode> getFileTree(Long projectId) {
        List<ProjectFile> projectFileList = projectFileRepository.findByProjectId(projectId);
        return projectFileMapper.toListOfFileNode(projectFileList);
    }

    @Override
    public FileContentResponse getFileContent(Long projectId, String path) {
        String cleanPath = path.startsWith("/") ? path.substring(1) : path;
        String objectKey = projectId + "/" + cleanPath;

        try {
            GetObjectRequest request = GetObjectRequest.builder()
                    .bucket(projectBucket)
                    .key(objectKey)
                    .build();

            try (ResponseInputStream<GetObjectResponse> inputStream = s3Client.getObject(request)) {
                String content = new String(
                        inputStream.readAllBytes(),
                        StandardCharsets.UTF_8);

                return new FileContentResponse(path, content);
            }

        } catch (Exception e) {
            log.error("Failed to read file: {}/{}", projectId, path, e);
            throw new RuntimeException("Failed to read file content", e);
        }
    }

    public FileContentResponse getFileContentv2(Long projectId, String path) {

        String objectName = projectId + "/" + path;
        try (
                InputStream is = minioClient.getObject(
                        GetObjectArgs.builder()
                                .bucket(BUCKET_NAME)
                                .object(objectName)
                                .build())) {

            String content = new String(is.readAllBytes(), StandardCharsets.UTF_8);
            return new FileContentResponse(path, content);
        } catch (Exception e) {
            log.error("Failed to read file: {}/{}", projectId, path, e);
            throw new RuntimeException("Failed to read file content", e);
        }
    }

    @Override
    public void saveFile(Long projectId, String filePath, String fileContent) {
        log.info("Saving file: {}", filePath);
        //Save the file Metadata in postgres
        //Save the content inside minio
        Project project = projectRepository.findById(projectId).orElseThrow(() -> new ResourceNotFoundException("Project", projectId.toString()));

        String cleanFilePath = filePath.startsWith("/") ? filePath.substring(1) : filePath;
        String objectKey = projectId + "/" + cleanFilePath;

        try {
            byte[] contentBytes = fileContent.getBytes(StandardCharsets.UTF_8);
            InputStream inputStream = new ByteArrayInputStream(contentBytes);
            // saving the file content

//            minioClient.putObject(
//                    PutObjectArgs.builder()
//                            .bucket(projectBucket)
//                            .object(objectKey)
//                            .stream(inputStream, contentBytes.length, -1)
//                            .contentType(determineContentType(filePath))
//                            .build());


            // 5. Create S3 PutObject request
            s3Client.putObject(PutObjectRequest.builder()
                    .bucket(projectBucket)
                    .key(objectKey)
                    .contentType(determineContentType(filePath))
                    .build(), RequestBody.fromBytes(contentBytes));


            log.info("File uploaded successfully: {}", objectKey);
            // Saving the metaData
            ProjectFile file = projectFileRepository.findByProjectIdAndPath(projectId, cleanFilePath)
                    .orElseGet(() -> ProjectFile.builder()
                            .project(project)
                            .path(cleanFilePath)
                            .minioObjectKey(objectKey) // Use the key we generated
                            .createdAt(LocalDateTime.now())
                            .build());

            file.setUpdatedAt(LocalDateTime.now());
            projectFileRepository.save(file);
            log.info("Saved file: {}", objectKey);
        } catch (Exception e) {
            log.error("Failed to save file {}/{}", projectId, cleanFilePath, e);
            throw new RuntimeException("File save failed", e);
        }
    }

    private String determineContentType(String path) {
        String type = URLConnection.guessContentTypeFromName(path);
        if (type != null) return type;
        if (path.endsWith(".jsx") || path.endsWith(".ts") || path.endsWith(".tsx")) return "text/javascript";
        if (path.endsWith(".json")) return "application/json";
        if (path.endsWith(".css")) return "text/css";

        return "text/plain";
    }
}
