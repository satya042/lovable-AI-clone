package com.project.lovableClone.config;

import com.project.lovableClone.dto.properties.RustFSProperties;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.CreateBucketRequest;

@Configuration
public class RustFSBucketInitializer {
    @Bean
    ApplicationRunner initializeBucket(
            S3Client s3Client,
            RustFSProperties properties
    ) {
        return args -> {
            String bucketName = properties.bucket();

            boolean bucketExists = s3Client.listBuckets()
                    .buckets()
                    .stream()
                    .anyMatch(bucket ->
                            bucket.name().equals(bucketName)
                    );

            if (!bucketExists) {
                s3Client.createBucket(
                        CreateBucketRequest.builder()
                                .bucket(bucketName)
                                .build()
                );
                System.out.println("Bucket created: " + bucketName);
            } else {
                System.out.println("Bucket already exists: " + bucketName);
            }
        };
    }
}
