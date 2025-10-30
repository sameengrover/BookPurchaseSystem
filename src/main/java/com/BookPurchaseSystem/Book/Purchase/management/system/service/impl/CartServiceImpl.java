package com.BookPurchaseSystem.Book.Purchase.management.system.service.impl;

import com.BookPurchaseSystem.Book.Purchase.management.system.dto.CartDTO;
import com.BookPurchaseSystem.Book.Purchase.management.system.entity.Cart;
import com.BookPurchaseSystem.Book.Purchase.management.system.repo.CartRepository;
import com.BookPurchaseSystem.Book.Purchase.management.system.service.CartService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;

    @Autowired
    private ModelMapper modelMapper;


    @Override
    public void addItemInCart(CartDTO cartDTO) {
        log.info("==> Entering Cart Service :: addItemInCart method <==");
        Cart cart = modelMapper.map(cartDTO, Cart.class);
        cartRepository.save(cart);
    }
}
