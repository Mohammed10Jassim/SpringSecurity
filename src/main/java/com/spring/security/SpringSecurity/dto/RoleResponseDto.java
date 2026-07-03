package com.spring.security.SpringSecurity.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RoleResponseDto
{
    private Long id;
    private String role;
    private String description;
}
