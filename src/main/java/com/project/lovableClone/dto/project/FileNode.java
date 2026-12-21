package com.project.lovableClone.dto.project;

public record FileNode(
        String path
//        Instant modifiedAt,
//        Long size,
//        String type
) {
    @Override
    public String toString() {
        return path;
    }
}
