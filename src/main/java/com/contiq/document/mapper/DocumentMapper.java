package com.contiq.document.mapper;

import com.contiq.document.dto.DocumentDto;
import com.contiq.document.model.Document;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DocumentMapper {

    @Mapping(target = "uploadedBy", expression = "java(document.getUploadedBy() != null ? document.getUploadedBy().getId() : null)")
    DocumentDto.Response toResponse(Document document);
}
