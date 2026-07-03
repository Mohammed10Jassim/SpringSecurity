package com.spring.security.SpringSecurity.serviceImpl;

import com.spring.security.SpringSecurity.dto.RoleDto;
import com.spring.security.SpringSecurity.dto.RoleResponseDto;
import com.spring.security.SpringSecurity.entity.RoleEntity;
import com.spring.security.SpringSecurity.exception.RoleNotFoundException;
import com.spring.security.SpringSecurity.mapper.RoleMapper;
import com.spring.security.SpringSecurity.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl
{
    private final RoleRepository roleRepository;

    public RoleResponseDto createRole(RoleDto roleDto)
    {
        RoleEntity roleEntity = RoleEntity.builder()
                .roleName(roleDto.getRole())
                .roleDescription(roleDto.getDescription())
                .build();
        RoleEntity savedRole = roleRepository.save(roleEntity);
        return RoleMapper.toDto(savedRole);
    }
    public List<RoleResponseDto> getRoles()
    {
        return roleRepository.findAll().stream().map(RoleMapper::toDto).toList();
    }

    public RoleResponseDto getRoleById(Long id)
    {
        return roleRepository.findById(id).map(RoleMapper::toDto).orElseThrow(()-> new RoleNotFoundException("Role not found"));
    }

}
