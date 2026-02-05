package com.copmap.patrol_service.domain.repository;

import com.copmap.patrol_service.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Long> {
}
