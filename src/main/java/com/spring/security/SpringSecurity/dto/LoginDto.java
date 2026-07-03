package com.spring.security.SpringSecurity.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoginDto
{
    private String username;
    private String password;
}
