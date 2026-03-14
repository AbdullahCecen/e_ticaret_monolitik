package com.abdullah.e_ticaret.domain.basket.impl;

import com.abdullah.e_ticaret.domain.basket.api.BasketDto;
import com.abdullah.e_ticaret.domain.basket.api.BasketMapper;
import com.abdullah.e_ticaret.domain.basket.api.BasketService;
import com.abdullah.e_ticaret.domain.basket.impl.basketproduct.BasketProduct;
import com.abdullah.e_ticaret.domain.basket.impl.basketproduct.BasketProductDto;
import com.abdullah.e_ticaret.domain.basket.impl.basketproduct.BasketProductMapper;
import com.abdullah.e_ticaret.domain.basket.impl.basketproduct.BasketProductServiceImpl;
import com.abdullah.e_ticaret.domain.product.impl.Product;
import com.abdullah.e_ticaret.domain.product.impl.ProductServiceImpl;
import com.abdullah.e_ticaret.domain.user.impl.User;
import com.abdullah.e_ticaret.domain.user.impl.UserServiceImpl;
import com.abdullah.e_ticaret.library.exaption.MyException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Optional; // Optional sınıfını import etmeyi unutmayın



@Service
public class BasketServiceImpl implements BasketService {
    @Autowired
    private BasketRepository basketRepository;
    @Autowired
    private BasketMapper mapper;
    @Autowired
    private BasketProductMapper basketProductMapper;

    @Autowired
    ProductServiceImpl productService;
    @Autowired
    UserServiceImpl userService;

    @Autowired
    private BasketProductServiceImpl basketProductService;


    private static final int ORDER_START = 0;
    private static final int ORDER_ONHEWAY = 1;
    private static final int ORDER_PREPARING = 2;
    private static final int ORDER_DONE = 3;
    @Override
    public BasketDto create(BasketDto dto) {
        Basket basket = mapper.dtoToEntity(dto);
        double totalPrice = basket.getBasketProductList().stream()
                .filter(bp -> bp.getProduct() != null)
                .mapToDouble(BasketProduct::getTotalPrice)
                .sum();
        basket.setTotalPrice(totalPrice);
        Basket saved = basketRepository.save(basket);
        return mapper.toDto(saved);
    }

    @Override
    public BasketDto get(Long id) {
        Basket basket = basketRepository.findById(id)
                .orElseThrow(() -> new MyException("Basket not found"));
        return mapper.toDto(basket);
    }

    @Override
    public void delete(Long id) {
        Basket basket = basketRepository.findById(id)
                .orElseThrow(() -> new MyException("Basket not found"));
        basketRepository.delete(basket);
    }

    @Override
    public BasketDto addProduct(Long userId, BasketProductDto productDto) {
        User user = userService.findUserById(userId.intValue());
        //Kullanıcının aktif sepeti var mı diye kontrol ediliyor
        Basket basket = basketRepository.findBasketByUserIdAndStatus(userId.intValue(), ORDER_START);
        // Eger sepet YOKSA (ilk kez ürün oluşturuluyor ise)
        if (basket == null) {
            basket = new Basket();

            Product foundProduct = productService.findProductById(productDto.getProductId());
            BasketProduct basketProduct = new BasketProduct();
            basketProduct.setProduct(foundProduct);
            basketProduct.setQuantity(productDto.getQuantity());
            basketProduct.setTotalPrice(foundProduct.getPrice() * productDto.getQuantity());

            // ternary operator ile yapilan kod
        /* basket.setBasketProductList(
                basket.getBasketProductList() == null ? new ArrayList<>() : basket.getBasketProductList()
        );*/
            if (basket.getBasketProductList() == null) {
                basket.setBasketProductList(new ArrayList<>());
            }
            basket.getBasketProductList().add(basketProduct);

            basket.setUser(user);

            //Guncel streamle yapilan kod
        /*basket.setTotalPrice(
                basket.getBasketProductList().stream()
                        .filter(bp  -> bp.getProduct() != null)
                        .mapToDouble(BasketProduct::getTotalPrice)
                        .sum()
        )*/
            double totalPrice = 0;
            for (BasketProduct bp : basket.getBasketProductList()) {
                //totalPrice += bp.getTotalPrice();
                totalPrice = totalPrice + bp.getTotalPrice();
            }
            basket.setTotalPrice(totalPrice);
            basket.setStatus(ORDER_START); // sepet durumunu baslangic olarak ayarlandi

            basketRepository.save(basket);
            return mapper.toDto(basket);
        } else {
            //EGER SEPET ZATEN VARSA
            // HATA BURADA DÜZELTİLDİ: basketId'yi de parametre olarak gönderin.
            // basketProductService'den gelen Optional nesnesini doğru şekilde ele alıyoruz
            Optional<BasketProduct> optionalBasketProduct = basketProductService.findByProductIdAndBasketId(productDto.getProductId(), basket.getId());

            BasketProduct basketProduct;

            if (optionalBasketProduct.isPresent()) {
                // Ürün zaten sepette var, Optional içindeki değeri alıyoruz
                basketProduct = optionalBasketProduct.get();
                // Miktarı ve toplam fiyatı güncelliyoruz
                basketProduct.setQuantity(basketProduct.getQuantity() + productDto.getQuantity());
                basketProduct.setTotalPrice(basketProduct.getProduct().getPrice() * basketProduct.getQuantity());
            } else {
                // ürün sepette yoksa yeni bir ürün oluştur
                Product foundProduct = productService.findProductById(productDto.getProductId());
                basketProduct = new BasketProduct();
                basketProduct.setProduct(foundProduct);
                basketProduct.setQuantity(productDto.getQuantity());
                basketProduct.setTotalPrice(foundProduct.getPrice() * productDto.getQuantity());
                basketProduct.setBasket(basket); // Yeni ürünü mevcut sepete bağlayın.

                if (basket.getBasketProductList() == null) {
                    basket.setBasketProductList(new ArrayList<>());
                }
                basket.getBasketProductList().add(basketProduct);
            }

            double totalPrice = 0;
            for (BasketProduct bp : basket.getBasketProductList()) {
                //totalPrice += bp.getTotalPrice();
                totalPrice = totalPrice + bp.getTotalPrice();
            }
            basket.setTotalPrice(totalPrice);
            return mapper.toDto(basketRepository.save(basket));
        }
    }

    @Override
    public Basket findBasketById(Long id) { // Parametre adı düzeltildi
        if (id == null) {
            throw new IllegalArgumentException("The given id must not be null");
        }
        return basketRepository.findById(id).orElseThrow();
    }
    @Override
    public BasketDto getActiveBasketByUserId(Long userId) {
        // Sepet ID'sini değil, Kullanıcı ID'sini kullanarak aktif sepeti bulur.
        // ORDER_START = 0 (aktif sepet durumu) olduğunu varsayıyorum.
        Basket basket = basketRepository.findBasketByUserIdAndStatus(userId.intValue(), ORDER_START);

        // Sepet bulunamazsa boş bir sepet DTO'su döndürün, böylece FE'de hata vermez.
        if (basket == null) {
            // Sepet yoksa, Kullanıcı ID'si ile yeni bir boş DTO oluşturup döndürün.
            BasketDto emptyDto = new BasketDto();
            emptyDto.setUserId(userId.intValue());
            emptyDto.setTotalPrice(0.0);
            emptyDto.setBasketProductList(Collections.emptyList());
            return emptyDto;
        }
        return mapper.toDto(basket);
    }

    private void recalculateBasketTotal(Basket basket) {
        double newTotal = basket.getBasketProductList().stream()
                .mapToDouble(BasketProduct::getTotalPrice)
                .sum();
        basket.setTotalPrice(newTotal);
    }

    @Override
    public BasketDto updateProductQuantity(Long userId, Long productId, int quantity) {
        // 1. Kullanıcının aktif sepetini bul
        Basket basket = basketRepository.findBasketByUserIdAndStatus(userId.intValue(), ORDER_START);
        if (basket == null) {
            throw new MyException("Aktif sepet bulunamadı.");
        }

        // 2. Miktar <= 0 ise ürünü kaldırma işlemini yap ve güncel sepeti döndür.
        if (quantity <= 0) {
            removeProduct(userId, productId);
            // Silme işlemi bittikten sonra güncel sepet DTO'sunu döndürüyoruz.
            // Bu, BasketController'ın beklediği dönüş tipini sağlar.
            // getActiveBasketByUserId metodu zaten BasketDto döndürüyor ve sepeti güncel okuyor.
            return getActiveBasketByUserId(userId);
        }

        // 3. Sepet içindeki ürünü bul (Miktar > 0 ise akış buradan devam eder)
        Optional<BasketProduct> optionalBp = basketProductService.findByProductIdAndBasketId(productId, basket.getId());

        if (optionalBp.isEmpty()) {
            throw new MyException("Sepette ürün bulunamadı: " + productId);
        }

        BasketProduct bp = optionalBp.get();

        // 4. Miktarı ve Toplam Fiyatı güncelle
        bp.setQuantity(quantity);
        bp.setTotalPrice(bp.getProduct().getPrice() * quantity);

        // 5. Sepeti yeniden hesapla ve kaydet
        recalculateBasketTotal(basket);
        return mapper.toDto(basketRepository.save(basket));
    }


    @Override
    public void removeProduct(Long userId, Long productId) {
        // 1. Kullanıcının aktif sepetini bul
        Basket basket = basketRepository.findBasketByUserIdAndStatus(userId.intValue(), ORDER_START);
        if (basket == null) {
            return; // Sepet yoksa yapacak bir şey yok
        }

        // 2. Sepet içindeki ürünü bul ve kaldır
        Optional<BasketProduct> optionalBp = basketProductService.findByProductIdAndBasketId(productId, basket.getId());

        if (optionalBp.isPresent()) {
            BasketProduct bpToRemove = optionalBp.get();

            // Sepetten BasketProduct'ı listeden ve veritabanından kaldır
            basket.getBasketProductList().remove(bpToRemove);

            // 3. Toplamı yeniden hesapla ve sepeti kaydet
            recalculateBasketTotal(basket);
            basketRepository.save(basket);

            // NOT: JPA CascadeType.ALL ve orphanRemoval = true ile BasketProduct silinmeli.
        }
        // Eğer ürün sepette yoksa sessizce devam et
    }
}