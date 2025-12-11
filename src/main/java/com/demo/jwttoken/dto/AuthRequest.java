package com.demo.jwttoken.dto;

public record AuthRequest (
        String username,
        String password
){
}
