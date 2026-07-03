package com.spring.security.SpringSecurity.exception;

public class RoleNotFoundException extends RuntimeException
{
    public RoleNotFoundException(String message)
    {
        super(message);
    }
}
