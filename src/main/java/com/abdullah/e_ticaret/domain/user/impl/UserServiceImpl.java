package com.abdullah.e_ticaret.domain.user.impl;

import com.abdullah.e_ticaret.domain.user.api.UserDto;
import com.abdullah.e_ticaret.domain.user.api.UserMapper;
import com.abdullah.e_ticaret.domain.user.api.UserService;
import com.abdullah.e_ticaret.domain.user.web.UserRequest;
import com.abdullah.e_ticaret.library.exaption.MyException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    @Autowired
    UserRepository repository;

    @Autowired
    private UserMapper mapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public UserDto create(UserRequest request) {
        logger.info("Creating user with request: {}", request);
        User user = mapper.toEntity(request);

        if (user.getRole() == null || user.getRole().isBlank()) {
            user.setRole("USER");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return mapper.toDto(repository.save(user));
    }

    @Override
    public UserDto getUser(Integer id) {
        return mapper.toDto(repository.findById(id)
                .orElseThrow(() -> new MyException("User not found")));
    }

    @Override
    public void deleteUser(UserDto dto) {
        if (dto == null || dto.getId() == null) {
            throw new MyException("User not found");
        }
        User user = repository.findById(dto.getId()).orElseThrow(() -> new MyException("User not found"));
        repository.delete(user);
    }

    @Override
    public UserDto update(UserDto dto) {
        logger.info("Updating user with dto: {}", dto);
        if (dto.getId() == null) {
            throw new MyException("User not found");
        }

        User existing = repository.findById(dto.getId())
                .orElseThrow(() -> new MyException("User not found"));

        existing.setUserName(dto.getUserName());
        existing.setEmail(dto.getEmail());

        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            existing.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        if (dto.getRole() != null) {
            existing.setRole(dto.getRole());
        }

        return mapper.toDto(repository.save(existing));
    }

    @Override
    public User findUserById(Integer userId) {
        if (userId == null) {
            throw new IllegalArgumentException("The given id must not be null");
        }
        return repository.findById(userId)
                .orElseThrow(() -> new MyException("User not found with id: " + userId));
    }

    public User findUserByEmail(String email) {
        return repository.findByEmail(email)
                .orElseThrow(() -> new MyException("User not found with email: " + email));
    }
}