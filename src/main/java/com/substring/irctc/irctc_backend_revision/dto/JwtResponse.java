package com.substring.irctc.irctc_backend_revision.dto;

import org.springframework.security.core.userdetails.UserDetails;

public record JwtResponse(
        String token,
        String username
) {
}
