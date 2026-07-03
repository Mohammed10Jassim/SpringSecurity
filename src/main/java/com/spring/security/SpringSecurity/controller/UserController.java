package com.spring.security.SpringSecurity.controller;
import com.spring.security.SpringSecurity.dto.LoginDto;
import com.spring.security.SpringSecurity.dto.LoginResponseDto;
import com.spring.security.SpringSecurity.dto.UserRequestDto;
import com.spring.security.SpringSecurity.security.JwtTokenGenerator;
import com.spring.security.SpringSecurity.serviceImpl.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserServiceImpl userServiceImpl;

    @Autowired
    private JwtTokenGenerator jwtTokenGenerator;

    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody UserRequestDto user)
    {
        return new ResponseEntity<>(userServiceImpl.createUser(user), HttpStatus.OK);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login (@RequestBody LoginDto dto)
    {
        System.out.println("Login Api Hit....");
        Authentication auth = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(dto.getUsername(), dto.getPassword()));

        if(!(auth.isAuthenticated()))
        {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }

        SecurityContextHolder.getContext().setAuthentication(auth);

        String token =  jwtTokenGenerator.generateToken(dto.getUsername());

        LoginResponseDto loginResponseDto = LoginResponseDto.builder()
                .accessToken(token)
                .build();

        return new ResponseEntity<>(loginResponseDto, HttpStatus.OK);

    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getAllUsers()
    {
        return new ResponseEntity<>(userServiceImpl.getAllUsers(),HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id)
    {
        return new ResponseEntity<>(userServiceImpl.getUserById(id),HttpStatus.OK);
    }




}
