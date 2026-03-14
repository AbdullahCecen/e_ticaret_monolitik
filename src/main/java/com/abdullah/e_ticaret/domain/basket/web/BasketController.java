package com.abdullah.e_ticaret.domain.basket.web;

import com.abdullah.e_ticaret.domain.basket.api.BasketDto;
import com.abdullah.e_ticaret.domain.basket.api.BasketService;
import com.abdullah.e_ticaret.domain.basket.impl.basketproduct.BasketProductDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/baskets")
public class BasketController {

    @Autowired
    private BasketService basketService;

    @PostMapping
    public ResponseEntity<BasketDto> createBasket(@RequestBody BasketDto dto) {
        BasketDto created = basketService.create(dto);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<BasketDto> getBasket(@PathVariable Integer userId) {
        // Hatalı Çağrı (Sepet ID'si sanıyordu):
        // BasketDto dto = basketService.get(Long.valueOf(userId));

        // DOĞRU ÇAĞRI (Kullanıcı ID'sine göre aktif sepeti çeker):
        BasketDto dto = basketService.getActiveBasketByUserId(Long.valueOf(userId));

        return ResponseEntity.ok(dto);
    }

    @PostMapping("/{userId}/addproduct")
    public ResponseEntity<BasketDto> addProduct(@PathVariable Integer userId, @RequestBody BasketProductDto productDto) {
        BasketDto updated = basketService.addProduct(Long.valueOf(userId), productDto); // Integer to Long dönüşümü
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteBasket(@PathVariable Integer userId) {
        basketService.delete(Long.valueOf(userId)); // Integer to Long dönüşümü
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{userId}/product/{productId}/quantity/{quantity}")
    public ResponseEntity<BasketDto> updateProductQuantity(
            @PathVariable Integer userId,
            @PathVariable Long productId,
            @PathVariable int quantity) {

        BasketDto updated = basketService.updateProductQuantity(Long.valueOf(userId), productId, quantity);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{userId}/product/{productId}")
    public ResponseEntity<Void> removeProduct(
            @PathVariable Integer userId,
            @PathVariable Long productId) {

        // Servis metodunu çağır (Geriye bir şey döndürmeyecek)
        basketService.removeProduct(Long.valueOf(userId), productId);

        // 204 No Content döndür (Başarılı silme)
        return ResponseEntity.noContent().build();
    }
}