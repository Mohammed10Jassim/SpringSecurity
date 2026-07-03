package com.spring.security.SpringSecurity.dto;


import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserRequestDto
{
    private String username;
    private String password;
    private List<Long> roleIds;
}
