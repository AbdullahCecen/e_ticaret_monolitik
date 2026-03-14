package com.abdullah.e_ticaret.domain.order.api;

import com.abdullah.e_ticaret.domain.order.impl.Order;
import com.abdullah.e_ticaret.domain.order.impl.OrderItem;
import com.abdullah.e_ticaret.domain.product.impl.Product;
import com.abdullah.e_ticaret.domain.user.impl.User;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class OrderMapper {

    public OrderDto toDto(Order order) {
        OrderDto dto = new OrderDto();
        dto.setId(order.getId());
        dto.setUserId(order.getUser() != null ? order.getUser().getId().longValue() : null);
        dto.setTotalPrice(order.getTotalPrice());
        dto.setStatus(order.getStatus());
        if (order.getItems() != null) {
            dto.setItems(order.getItems().stream()
                    .map(this::toItemDto)
                    .collect(Collectors.toList()));
        } else {
            dto.setItems(Collections.emptyList());
        }
        return dto;
    }

    public Order toEntity(OrderDto dto) {
        Order order = new Order();
        order.setId(dto.getId());
        order.setTotalPrice(dto.getTotalPrice());
        order.setStatus(dto.getStatus());
        if (dto.getUserId() != null) {
            User user = new User();
            user.setId(dto.getUserId().intValue());
            order.setUser(user);
        }
        if (dto.getItems() != null) {
            List<OrderItem> items = dto.getItems().stream()
                    .map(this::toItemEntity)
                    .peek(item -> item.setOrder(order))
                    .collect(Collectors.toList());
            order.setItems(items);
        }
        return order;
    }

    public OrderItemDto toItemDto(OrderItem item) {
        OrderItemDto dto = new OrderItemDto();
        dto.setId(item.getId());
        dto.setProductId(item.getProduct() != null ? item.getProduct().getId() : null);
        dto.setQuantity(item.getQuantity());
        dto.setTotalPrice(item.getTotalPrice());
        return dto;
    }

    public OrderItem toItemEntity(OrderItemDto dto) {
        OrderItem item = new OrderItem();
        item.setId(dto.getId());
        item.setQuantity(dto.getQuantity());
        item.setTotalPrice(dto.getTotalPrice());
        if (dto.getProductId() != null) {
            Product product = new Product();
            product.setId(dto.getProductId());
            item.setProduct(product);
        }
        return item;
    }
}