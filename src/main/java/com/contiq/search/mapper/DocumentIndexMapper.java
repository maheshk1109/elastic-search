package com.contiq.search.mapper;

import com.contiq.document.model.Document;
import com.contiq.search.model.DocumentIndex;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DocumentIndexMapper {

    @Mapping(target = "id", expression = "java(document.getId().toString())")
    @Mapping(target = "documentId", source = "document.id")
    @Mapping(target = "uploadedBy", expression = "java(document.getUploadedBy() != null ? document.getUploadedBy().getId() : null)")
    @Mapping(target = "documentName", source = "document.name")
    @Mapping(target = "fileType", source = "document.type")
    @Mapping(target = "content", source = "content")
    @Mapping(target = "createdAt", expression = "java(java.time.LocalDateTime.now(java.time.ZoneOffset.UTC).toString())")
    DocumentIndex toIndex(Document document, String content);
}
