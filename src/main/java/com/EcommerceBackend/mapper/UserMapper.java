package com.EcommerceBackend.mapper;

import org.springframework.stereotype.Component;

import com.EcommerceBackend.dto.UserDto;
import com.EcommerceBackend.entity.User;

@Component
public class UserMapper {
    
    public UserDto toDto(User user){
        if(user == null) 
            return null;
        return UserDto.builder()
        .id(user.getId())
        .fullName(user.getFullName())
        .email(user.getEmail())
        .role(user.getRole())
        .active(user.isActive())
        .build();
    }

    public User toEntity(UserDto dto){
        if (dto == null) return null;
        return User.builder()
        .id(dto.getId())
        .fullName(dto.getFullName())
        .email(dto.getEmail())
        .role(dto.getRole())
        .active(dto.isActive())
        .build();        
    }
}
