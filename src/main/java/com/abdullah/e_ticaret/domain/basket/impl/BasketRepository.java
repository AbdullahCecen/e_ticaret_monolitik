package com.abdullah.e_ticaret.domain.basket.impl;

import org.springframework.data.jpa.repository.JpaRepository;



public interface BasketRepository extends JpaRepository<Basket, Long> {
    Basket findBasketByUserIdAndStatus(int userId, int status);
}