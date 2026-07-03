package com.spring.security.SpringSecurity.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RoleDto
{
    private String role;
    private String description;
}
