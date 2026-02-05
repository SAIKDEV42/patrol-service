package com.copmap.patrol_service.domain.repository;

import com.copmap.patrol_service.domain.entity.PatrolEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatrolEventRepo extends JpaRepository<PatrolEvent,Long> {
}
