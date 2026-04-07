package com.abc.SpringSecurityExample.DTOs;


import com.abc.SpringSecurityExample.entity.Role;

import java.util.List;

public record AdminStatistics(long totalUsers, long enabledUsers, List<Role> roles) {
}
