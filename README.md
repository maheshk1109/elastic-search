# Contiq — Spring Boot + Elasticsearch

## Project Overview
File upload and search application using Spring Boot, JPA, PostgreSQL and Elasticsearch.

## DB Design
[View DB Design on DbDiagram.io](https://dbdiagram.io/d/DB-designElastic-Search-6a43c5e336d348d120370c15)

### Tables
- `organisations` — top level entity
- `users` — belongs to organisation
- `projects` — belongs to organisation
- `documents` — belongs to project, indexed in Elasticsearch

## Tech Stack
- Java 17
- Spring Boot 3.x
- Spring Data JPA + Hibernate
- PostgreSQL
- Elasticsearch 8.x
- Swagger / OpenAPI

## API Design
Swagger UI available at: `http://localhost:8080/swagger-ui.html` (after running the app)
