package com.abdullah.e_ticaret.domain.user.web;

import lombok.Data;

@Data
public class UserRequest {
    private Integer id;
    private String userName;
    private String password;
    private String email;
    private String role;
}