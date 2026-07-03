package com.spring.security.SpringSecurity.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @GetMapping("/hello")
    public String hello()
    {
        return "Hello World...";
    }
    @GetMapping("/hey")
    public String hey()
    {
        return "Hey World...";
    }
    @GetMapping("/hi")
    public String hi()
    {
        return "Hey World...";
    }
    @GetMapping("/csrf")
    public CsrfToken getToken(HttpServletRequest request)
    {
        return (CsrfToken) request.getAttribute(CsrfToken.class.getName());
    }

}
