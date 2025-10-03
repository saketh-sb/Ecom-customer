package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.entities.CartItem;
import com.example.demo.entities.ProductResponse;
import com.example.demo.exception.OutOfStockException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.feign.ProductClient;
import com.example.demo.repository.CartItemRepository;



@Service
@Transactional
public class CartService {
    private final CartItemRepository cartRepo;
    private final ProductClient productClient;

    public CartService(CartItemRepository cartRepo, ProductClient productClient) {
        this.cartRepo = cartRepo;
        this.productClient = productClient;
    }

    public CartItem addToCart(Long customerId, Long productId, int qty) {
        ProductResponse product = productClient.getProduct(productId);
        if (product == null) throw new ResourceNotFoundException("Product not found with id " + productId);

        if (product.getStockQuantity() < qty) {
            throw new OutOfStockException("Not enough stock for product " + product.getName());
        }

        
        CartItem cartItem = new CartItem(customerId,productId,qty);

        return cartRepo.save(cartItem);
    }

    public List<CartItem> getCart(Long customerId) {
        return cartRepo.findByCustomerId(customerId);
    }

    public void removeFromCart(Long customerId, Long productId) {
        cartRepo.deleteByCustomerIdAndProductId(customerId, productId);
    }

    public void clearCart(Long customerId) {
        cartRepo.findByCustomerId(customerId).forEach(cartRepo::delete);
    }
}
