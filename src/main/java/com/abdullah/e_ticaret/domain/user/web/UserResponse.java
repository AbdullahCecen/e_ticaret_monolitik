package com.abdullah.e_ticaret.domain.user.web;

import lombok.Data;

@Data
public class UserResponse {
    private Integer id;
    private String userName;
    private String email;
}