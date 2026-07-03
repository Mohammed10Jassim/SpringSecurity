package com.spring.security.SpringSecurity.repository;

import com.spring.security.SpringSecurity.entity.RoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<RoleEntity, Long>
{
    Optional<RoleEntity> findByRoleName(String roleName);
}
