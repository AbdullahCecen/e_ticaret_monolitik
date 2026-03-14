package com.abdullah.e_ticaret.domain.order.web;

import com.abdullah.e_ticaret.domain.order.api.OrderDto;
import com.abdullah.e_ticaret.domain.order.api.OrderService;
import com.abdullah.e_ticaret.domain.order.api.OrderStatus;
import com.abdullah.e_ticaret.library.response.BaseResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<BaseResponse<OrderDto>> create(@Valid @RequestBody OrderDto dto) {
        return ResponseEntity.ok(BaseResponse.success(orderService.create(dto)));
    }

    @GetMapping("/{userId}")
    @PreAuthorize("hasRole('ADMIN') or authentication.principal.id == #userId")
    public ResponseEntity<BaseResponse<List<OrderDto>>> getByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(BaseResponse.success(orderService.getByUserId(userId)));
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BaseResponse<List<OrderDto>>> getAll() {
        return ResponseEntity.ok(BaseResponse.success(orderService.getAll()));
    }

    @PatchMapping("/{orderId}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BaseResponse<OrderDto>> updateStatus(@PathVariable Long orderId, @RequestBody OrderStatus status) {
        return ResponseEntity.ok(BaseResponse.success(orderService.updateStatus(orderId, status.name())));
    }
}