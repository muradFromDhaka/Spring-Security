package com.abc.SpringSecurityExample.Mapper;

import com.abc.SpringSecurityExample.DTOs.RoleDTO;
import com.abc.SpringSecurityExample.entity.Role;
import org.springframework.stereotype.Component;

@Component
public class RoleMapper {

    public Role mapToEntity(final RoleDTO roleDTO, final Role role) {
        role.setRoleDescription(roleDTO.getRoleDescription());
        return role;
    }

    public RoleDTO mapToDTO(final Role role, final RoleDTO roleDTO) {
        roleDTO.setRoleName(role.getRoleName());
        roleDTO.setRoleDescription(role.getRoleDescription());
        return roleDTO;
    }


}
