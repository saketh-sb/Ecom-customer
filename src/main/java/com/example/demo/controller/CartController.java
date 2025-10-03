package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entities.CartItem;
import com.example.demo.service.CartService;

@RestController
@RequestMapping("/customers/{customerId}/cart")
public class CartController {
    private final CartService service;

    public CartController(CartService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public CartItem addToCart(@PathVariable("customerId") Long customerId,
                              @RequestParam("productId") Long productId,
                              @RequestParam("qty") int qty) {
        return service.addToCart(customerId, productId, qty);
    }

    @GetMapping
    public List<CartItem> getCart(@PathVariable("customerId") Long customerId) {
        return service.getCart(customerId);
    }

    @DeleteMapping("/remove/{productId}")
    public String removeFromCart(@PathVariable("customerId") Long customerId, @PathVariable("productId") Long productId) {
        service.removeFromCart(customerId, productId);
        return "Removed from cart!";
    }

    @DeleteMapping("/clear")
    public String clearCart(@PathVariable("customerId") Long customerId) {
        service.clearCart(customerId);
        return "Cart cleared!";
    }
}
