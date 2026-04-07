package com.abc.SpringSecurityExample.DTOs;




import com.abc.SpringSecurityExample.entity.User;

public record JwtResponse(
        String jwtToken,
        User user
) {}