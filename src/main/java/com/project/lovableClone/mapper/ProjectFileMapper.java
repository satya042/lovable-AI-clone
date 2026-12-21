package com.project.lovableClone.mapper;

import com.project.lovableClone.dto.project.FileNode;
import com.project.lovableClone.entity.ProjectFile;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectFileMapper {

    List<FileNode> toListOfFileNode(List<ProjectFile> projectFileList);
}
