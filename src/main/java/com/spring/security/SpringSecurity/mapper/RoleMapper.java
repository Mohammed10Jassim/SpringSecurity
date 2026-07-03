package com.spring.security.SpringSecurity.mapper;

import com.spring.security.SpringSecurity.dto.RoleResponseDto;
import com.spring.security.SpringSecurity.entity.RoleEntity;
import org.springframework.stereotype.Component;


@Component
public class RoleMapper
{
    public static RoleResponseDto toDto(RoleEntity roleEntity)
    {
        return RoleResponseDto.builder()
                .id(roleEntity.getId())
                .role(roleEntity.getRoleName())
                .description(roleEntity.getRoleDescription())
                .build();
    }
}
