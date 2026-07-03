package com.spring.security.SpringSecurity.security;

import com.spring.security.SpringSecurity.entity.UserEntity;
import com.spring.security.SpringSecurity.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class CustomerUserDetailService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity user = userRepository.findByUsernameAndIsActive(username,true).orElseThrow(()-> new UsernameNotFoundException("User Not find "));
        return new CustomUserDetails(user);
    }
}
