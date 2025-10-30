package com.BookPurchaseSystem.Book.Purchase.management.system.dto;

import com.BookPurchaseSystem.Book.Purchase.management.system.entity.Cart;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CartItemDTO {

    @Id
    private String id;

    private String productId;

    private String productName;

    private String quantity;

    private String price;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cart_id")
    private Cart cart;
}
