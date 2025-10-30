package com.BookPurchaseSystem.Book.Purchase.management.system.repo;

import com.BookPurchaseSystem.Book.Purchase.management.system.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart, String> {
}
