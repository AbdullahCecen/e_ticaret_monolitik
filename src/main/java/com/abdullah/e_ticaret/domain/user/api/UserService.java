package com.abdullah.e_ticaret.domain.user.api;

import com.abdullah.e_ticaret.domain.user.impl.User;
import com.abdullah.e_ticaret.domain.user.web.UserRequest;

public interface UserService {
    UserDto create(UserRequest request); // Tek tanım
    UserDto getUser(Integer id);
    void deleteUser(UserDto dto);
    UserDto update(UserDto dto);
    User findUserById(Integer id);
}