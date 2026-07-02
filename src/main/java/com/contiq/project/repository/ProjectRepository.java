package com.contiq.project.repository;

import com.contiq.project.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, Long> {
    List<Project> findByOrganisationId(Long organisationId);
    boolean existsByNameAndOrganisationId(String name, Long organisationId);
}
