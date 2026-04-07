package com.abc.SpringSecurityExample.DTOs;

import java.util.Set;

public record RoleUpdateRequest(Set<String> roles) {
}
