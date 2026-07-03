package com.spring.security.SpringSecurity.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserResponseDto
{
    private Long id;
    private String username;
    private boolean isActive;
    private List<String> roles;
}
