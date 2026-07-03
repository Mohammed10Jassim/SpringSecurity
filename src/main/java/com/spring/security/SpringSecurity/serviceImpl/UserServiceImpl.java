package com.spring.security.SpringSecurity.serviceImpl;

import com.spring.security.SpringSecurity.dto.UserRequestDto;
import com.spring.security.SpringSecurity.dto.UserResponseDto;
import com.spring.security.SpringSecurity.entity.RoleEntity;
import com.spring.security.SpringSecurity.entity.UserEntity;
import com.spring.security.SpringSecurity.mapper.UserMapper;
import com.spring.security.SpringSecurity.repository.RoleRepository;
import com.spring.security.SpringSecurity.repository.UserRepository;
import com.spring.security.SpringSecurity.security.CustomUserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class UserServiceImpl
{

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public UserResponseDto createUser(UserRequestDto userRequestDto) {

        Set<RoleEntity> roles = new HashSet<>(roleRepository.findAllById(userRequestDto.getRoleIds()));

        UserEntity userEntity =  UserEntity.builder()
                .username(userRequestDto.getUsername())
                .password(passwordEncoder.encode(userRequestDto.getPassword()))
                .setOfRoles(roles)
                .isActive(true)
                .build();
        UserEntity savedUser  = userRepository.save(userEntity);
        return UserMapper.toDto(savedUser);
    }

    public List<UserResponseDto> getAllUsers()
    {
        return userRepository.findAll().stream().map(UserMapper::toDto).toList();
    }

    public UserResponseDto getUserById(Long id)
    {
        UserEntity userEntity= userRepository.findById(id).orElseThrow(()-> new UsernameNotFoundException("User not found"));
        return UserMapper.toDto(userEntity);
    }

    public UserEntity getUserByToken()
    {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();
        Long userId = customUserDetails.getUserId();
        return userRepository.findById(userId).orElseThrow(()-> new UsernameNotFoundException("User not found"));
    }

    public UserResponseDto updateUserById(UserRequestDto userRequestDto) {

        Long id = getUserByToken().getId();
        UserEntity userEntity = userRepository.findById(id).orElseThrow(()-> new UsernameNotFoundException("User not found"));
        if(userRequestDto.getUsername() !=null)
        {
            userEntity.setUsername(userRequestDto.getUsername());
        }
        if(userRequestDto.getPassword() !=null)
        {
            userEntity.setPassword(passwordEncoder.encode(userRequestDto.getPassword()));
        }

        UserEntity savedUser = userRepository.save(userEntity);
        return UserMapper.toDto(savedUser);

    }
}
