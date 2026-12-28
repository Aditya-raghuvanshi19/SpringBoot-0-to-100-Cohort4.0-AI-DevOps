package com.week5.SecurityApp.SecurityApplication.dto;


import com.week5.SecurityApp.SecurityApplication.entities.enums.Permission;
import com.week5.SecurityApp.SecurityApplication.entities.enums.Role;
import lombok.Data;

import java.util.Set;

@Data
public class SignUpDto {
    private String email;
    private String password;
    private String name;
    private Set<Role> roles; // this is not ideal to provide the role at the signUp process in production application , we provide the role later on
    private Set<Permission> permissions;
}
