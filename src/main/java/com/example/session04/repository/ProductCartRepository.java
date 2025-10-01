package com.example.session04.repository;

import com.example.session04.model.entity.ProductCart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductCartRepository extends JpaRepository<ProductCart, Long> {
    public ProductCart findProductCartByProductId(long productId);
}
