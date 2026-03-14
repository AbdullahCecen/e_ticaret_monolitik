package com.abdullah.e_ticaret.domain.user.web;

import com.abdullah.e_ticaret.domain.user.api.UserDto;
import com.abdullah.e_ticaret.domain.user.api.UserMapper;
import com.abdullah.e_ticaret.domain.user.api.UserService;
import com.abdullah.e_ticaret.library.response.BaseResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService service;
    @Autowired
    private UserMapper mapper;

    @PostMapping
    public ResponseEntity<UserResponse> create(@RequestBody UserRequest request) {
        UserDto dto = service.create(request);
        return ResponseEntity.ok(mapper.toResponse(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse<Void>> delete(@PathVariable Integer id) {
        UserDto dto = service.getUser(id);
        service.deleteUser(dto);
        BaseResponse<Void> response = new BaseResponse<>();
        response.setStatusCode(200);
        response.setMessage("User deleted.");
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> update(@PathVariable Integer id, @RequestBody UserRequest request) {
        UserDto dto = mapper.toDto(request); // Artık sorun yok
        dto.setId(id);
        UserDto updated = service.update(dto);
        return ResponseEntity.ok(mapper.toResponse(updated));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> get(@PathVariable Integer id) {
        UserDto dto = service.getUser(id);
        return ResponseEntity.ok(mapper.toResponse(dto));
    }
}