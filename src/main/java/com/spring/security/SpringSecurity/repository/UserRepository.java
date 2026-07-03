package com.spring.security.SpringSecurity.repository;

import com.spring.security.SpringSecurity.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

    Optional<UserEntity> findByUsernameAndIsActive(String username,Boolean isActive);
}
