package com.abdullah.e_ticaret.domain.basket.impl.basketproduct;

import com.abdullah.e_ticaret.domain.basket.impl.Basket;
import com.abdullah.e_ticaret.domain.product.impl.Product;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BasketProduct {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private int quantity; // count yerine quantity
    private double totalPrice; // totalAmount yerine totalPrice

    @ManyToOne
    @JoinColumn(name = "basket_id", referencedColumnName = "id")
    private Basket basket;

    @ManyToOne
    @JoinColumn(name = "product_id", referencedColumnName = "id")
    private Product product;
}