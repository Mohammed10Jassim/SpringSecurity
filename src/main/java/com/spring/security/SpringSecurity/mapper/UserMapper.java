package com.spring.security.SpringSecurity.mapper;

import com.spring.security.SpringSecurity.dto.UserResponseDto;
import com.spring.security.SpringSecurity.entity.RoleEntity;
import com.spring.security.SpringSecurity.entity.UserEntity;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;


@Component
public class UserMapper
{
    public static UserResponseDto toDto(UserEntity user)
    {
        var roles = user.getSetOfRoles().stream().map(RoleEntity::getRoleName).collect(Collectors.toList());
        return UserResponseDto.builder()
                .id(user.getId())
                .username(user.getUsername())
                .isActive(user.getIsActive())
                .roles(roles)
                .build();
    }

    public static UserEntity toEntity(UserResponseDto dto)
    {
        return UserEntity.builder()
                .username(dto.getUsername())
                .isActive(dto.isActive())
                .build();
    }
}
