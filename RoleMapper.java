package com.example.productmanagement.mapper;

import com.example.productmanagement.dto.roleDto;
import com.example.productmanagement.entity.Roles;

public class RoleMapper {
    public static roleDto mapToRoleDto(Roles roles){
        roleDto roleDto = new roleDto();
        roleDto.setRoleId(roles.getRoleId());
        roleDto.setRoleName(roles.getRoleName());
        return roleDto;
    }

    public static Roles mapToRole(roleDto roleDto){
        Roles roles = new Roles();
        roles.setRoleId(roleDto.getRoleId());
        roles.setRoleName(roleDto.getRoleName());
        return roles;
       
    }

}
