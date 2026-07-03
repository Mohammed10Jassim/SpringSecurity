package com.spring.security.SpringSecurity.controller;

import com.spring.security.SpringSecurity.dto.RoleDto;
import com.spring.security.SpringSecurity.serviceImpl.RoleServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/role")
public class RoleController
{
    private final RoleServiceImpl  roleService;

    @PostMapping("/create")
    public ResponseEntity<?> createRole(@RequestBody RoleDto role)
    {
        return new ResponseEntity<>(roleService.createRole(role), HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<?> getRoles()
    {
        return new ResponseEntity<>(roleService.getRoles(), HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getRole(@PathVariable Long id)
    {
        return new ResponseEntity<>(roleService.getRoleById(id), HttpStatus.OK);
    }
}
