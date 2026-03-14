package com.abdullah.e_ticaret.domain.user.api;

import com.abdullah.e_ticaret.domain.user.impl.User;
import com.abdullah.e_ticaret.domain.user.web.UserRequest;
import com.abdullah.e_ticaret.domain.user.web.UserResponse;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public User toEntity(UserDto dto) {
        User user = new User();
        user.setId(dto.getId());
        user.setUserName(dto.getUserName());
        user.setPassword(dto.getPassword());
        user.setEmail(dto.getEmail());
        user.setRole(dto.getRole());
        return user;
    }

    public UserDto toDto(User user) {
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setUserName(user.getUserName());
        dto.setPassword(user.getPassword());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        return dto;
    }

    public User toEntity(UserRequest request) {
        User user = new User();
        user.setId(request.getId());
        user.setUserName(request.getUserName());
        user.setPassword(request.getPassword());
        user.setEmail(request.getEmail());
        user.setRole(request.getRole()); // Role alanı eklendi
        return user;
    }

    public UserDto toDto(UserRequest request) {
        UserDto dto = new UserDto();
        dto.setId(request.getId());
        dto.setUserName(request.getUserName());
        dto.setPassword(request.getPassword());
        dto.setEmail(request.getEmail());
        dto.setRole(request.getRole()); // Role alanı eklendi
        return dto;
    }

    public UserResponse toResponse(UserDto dto) {
        UserResponse response = new UserResponse();
        if (dto != null) {
            response.setId(dto.getId());
            response.setUserName(dto.getUserName());
            response.setEmail(dto.getEmail());
        }
        return response;
    }
}