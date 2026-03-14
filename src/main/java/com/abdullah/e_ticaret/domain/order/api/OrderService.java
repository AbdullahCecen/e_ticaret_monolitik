package com.abdullah.e_ticaret.domain.order.api;

import java.util.List;

public interface OrderService {
    OrderDto create(OrderDto dto);
    List<OrderDto> getByUserId(Long userId);
    List<OrderDto> getAll();
    OrderDto updateStatus(Long orderId, String status);
}