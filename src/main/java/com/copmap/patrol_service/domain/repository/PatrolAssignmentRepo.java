package com.copmap.patrol_service.domain.repository;

import com.copmap.patrol_service.domain.entity.PatrolAssignment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatrolAssignmentRepo extends JpaRepository<PatrolAssignment,Long> {
}
