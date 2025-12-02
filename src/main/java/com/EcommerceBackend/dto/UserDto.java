package com.EcommerceBackend.dto;

import com.EcommerceBackend.entity.UserRole;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class UserDto {

    private Long id;

    @NotBlank(message = "name is required")
    private String fullName;

    @Email(message = "Email is invalid")
    @NotBlank(message = "email is required")
    private String email;


    private UserRole role;
    

    private boolean active;
    

}
