package com.BookPurchaseSystem.Book.Purchase.management.system.controller;

import com.BookPurchaseSystem.Book.Purchase.management.system.dto.CartDTO;
import com.BookPurchaseSystem.Book.Purchase.management.system.service.CartService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/cart")
@Slf4j
public class CartController {

    private final CartService cartService;

    @PostMapping("/addItemInCart")
    public void addItemInCart(@RequestBody CartDTO cartDTO){
        cartService.addItemInCart(cartDTO);
        log.info("Item added to the cart successfully");
    }


}
