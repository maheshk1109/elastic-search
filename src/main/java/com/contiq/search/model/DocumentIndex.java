package com.contiq.search.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

/**
 * Elasticsearch document index.
 * Stores extracted text content from uploaded files for full-text search.
 */
@Data
@NoArgsConstructor
@Document(indexName = "documents")
public class DocumentIndex {

    @Id
    private String id;

    @Field(type = FieldType.Long)
    private Long documentId;

    @Field(type = FieldType.Long)
    private Long projectId;

    @Field(type = FieldType.Long)
    private Long organisationId;

    @Field(type = FieldType.Keyword)
    private String documentName;

    @Field(type = FieldType.Text, analyzer = "standard")
    private String content;

    @Field(type = FieldType.Keyword)
    private String fileType;

    @Field(type = FieldType.Date)
    private String createdAt;
}
