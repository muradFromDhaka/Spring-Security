package com.abc.SpringSecurityExample.DTOs;

// DTO for update requests
public record UserUpdateRequest(String firstName, String lastName, String email) {
}
