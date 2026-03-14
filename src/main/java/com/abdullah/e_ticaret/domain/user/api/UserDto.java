package com.abdullah.e_ticaret.domain.user.api;

import lombok.Data;

@Data
public class UserDto {
    private Integer id;
    private String userName;
    private String password;
    private String email;
    private String role;

}