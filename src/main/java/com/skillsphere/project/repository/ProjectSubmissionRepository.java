package com.skillsphere.project.repository;

import com.skillsphere.project.entity.ProjectSubmission;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectSubmissionRepository extends JpaRepository<ProjectSubmission, Long> {
}
