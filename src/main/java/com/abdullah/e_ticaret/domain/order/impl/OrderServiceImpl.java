package com.abdullah.e_ticaret.domain.order.impl;

import com.abdullah.e_ticaret.domain.basket.api.BasketDto;
import com.abdullah.e_ticaret.domain.basket.api.BasketService;
import com.abdullah.e_ticaret.domain.order.api.OrderDto;
import com.abdullah.e_ticaret.domain.order.api.OrderMapper;
import com.abdullah.e_ticaret.domain.order.api.OrderService;
import com.abdullah.e_ticaret.domain.order.api.OrderStatus;
import com.abdullah.e_ticaret.domain.product.impl.Product;
import com.abdullah.e_ticaret.domain.product.impl.ProductServiceImpl;
import com.abdullah.e_ticaret.domain.user.impl.User;
import com.abdullah.e_ticaret.domain.user.impl.UserServiceImpl;
import com.abdullah.e_ticaret.library.exaption.MyException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private BasketService basketService;

    @Autowired
    private UserServiceImpl userService;

    @Autowired
    private ProductServiceImpl productService;

    private static final String ORDER_PREPARING = "PREPARING";

    @Override
    public OrderDto create(OrderDto dto) {
        if (dto.getUserId() == null) {
            throw new MyException("User ID cannot be null");
        }
        User user = userService.findUserById(dto.getUserId().intValue());
        if (user == null) {
            throw new MyException("User not found");
        }

        BasketDto basketDto = basketService.get(dto.getUserId());
        if (basketDto == null || basketDto.getBasketProductList().isEmpty()) {
            throw new MyException("Basket is empty or not found");
        }

        Order order = orderMapper.toEntity(dto);
        order.setUser(user);
        order.setStatus(ORDER_PREPARING);

        List<OrderItem> items = basketDto.getBasketProductList().stream()
                .map(bp -> {
                    Product product = productService.findProductById(bp.getProductId());
                    if (product == null) {
                        throw new MyException("Product not found with ID: " + bp.getProductId());
                    }
                    return OrderItem.builder()
                            .product(product)
                            .quantity(bp.getQuantity())
                            .totalPrice(bp.getTotalPrice())
                            .build();
                })
                .peek(item -> item.setOrder(order))
                .collect(Collectors.toList());

        order.setItems(items);
        order.setTotalPrice(basketDto.getTotalPrice());

        Order saved = orderRepository.save(order);

        basketService.delete(dto.getUserId());

        return orderMapper.toDto(saved);
    }

    @Override
    public List<OrderDto> getByUserId(Long userId) {
        if (userId == null) {
            throw new MyException("User ID cannot be null");
        }
        return orderRepository.findByUserId(userId.intValue())
                .stream()
                .map(orderMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<OrderDto> getAll() {
        return orderRepository.findAll()
                .stream()
                .map(orderMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public OrderDto updateStatus(Long orderId, String status) {
        try {
            OrderStatus.valueOf(status); // Geçerli bir enum değeri mi kontrol et
        } catch (IllegalArgumentException e) {
            throw new MyException("Invalid status: " + status);
        }
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new MyException("Order not found with ID: " + orderId));
        order.setStatus(status);
        Order updated = orderRepository.save(order);
        return orderMapper.toDto(updated);
    }
}