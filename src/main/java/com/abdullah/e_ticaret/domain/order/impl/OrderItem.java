package com.abdullah.e_ticaret.domain.order.impl;

import com.abdullah.e_ticaret.domain.product.impl.Product;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "order_items") // Tablo adını "order_items" olarak değiştir
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;

    private int quantity;
    private double totalPrice;
}