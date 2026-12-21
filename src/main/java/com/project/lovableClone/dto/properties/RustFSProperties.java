package com.project.lovableClone.dto.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "storage.rustfs")
public record RustFSProperties (
    String endpoint,
    String accessKey,
    String secretKey,
    String bucket,
    String region
) {

}
