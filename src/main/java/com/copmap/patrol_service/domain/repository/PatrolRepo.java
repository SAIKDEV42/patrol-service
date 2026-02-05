package com.copmap.patrol_service.domain.repository;

import com.copmap.patrol_service.domain.entity.Patrol;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatrolRepo extends JpaRepository<Patrol,Long> {
}
