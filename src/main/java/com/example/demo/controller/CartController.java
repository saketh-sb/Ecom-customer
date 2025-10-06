package com.example.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entities.CartItem;
import com.example.demo.service.CartService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/customers/{customerId}/cart")
@Tag(name = "Cart API", description = "Shopping cart operations for customers")
public class CartController {
	
	private final CartService service;

	public CartController(CartService service) {
		this.service = service;
	}

	@Operation(
		summary = "Add item to cart",
		description = "Add a product to the customer's shopping cart with specified quantity"
	)
	@ApiResponse(
		responseCode = "200",
		description = "Item added to cart successfully",
		content = @Content(schema = @Schema(implementation = CartItem.class))
	)
	@ApiResponse(responseCode = "404", description = "Customer or product not found")
	@ApiResponse(responseCode = "400", description = "Invalid quantity or parameters")
	@PostMapping("/add")
	public CartItem addToCart(
			@Parameter(description = "ID of the customer", required = true, example = "1")
			@PathVariable("customerId") Long customerId,
			@Parameter(description = "ID of the product to add", required = true, example = "10")
			@RequestParam("productId") Long productId,
			@Parameter(description = "Quantity to add", required = true, example = "2")
			@RequestParam("qty") int qty) {
		return service.addToCart(customerId, productId, qty);
	}

	@Operation(
		summary = "Get customer's cart",
		description = "Retrieve all items in the customer's shopping cart"
	)
	@ApiResponse(
		responseCode = "200",
		description = "Cart items retrieved successfully",
		content = @Content(schema = @Schema(implementation = CartItem.class))
	)
	@ApiResponse(responseCode = "404", description = "Customer not found")
	@GetMapping
	public List<CartItem> getCart(
			@Parameter(description = "ID of the customer", required = true, example = "1")
			@PathVariable("customerId") Long customerId) {
		return service.getCart(customerId);
	}

	@Operation(
		summary = "Remove item from cart",
		description = "Remove a specific product from the customer's cart"
	)
	@ApiResponse(responseCode = "200", description = "Item removed successfully")
	@ApiResponse(responseCode = "404", description = "Customer or product not found in cart")
	@DeleteMapping("/remove/{productId}")
	public ResponseEntity<String> removeFromCart(
			@Parameter(description = "ID of the customer", required = true, example = "1")
			@PathVariable("customerId") Long customerId,
			@Parameter(description = "ID of the product to remove", required = true, example = "10")
			@PathVariable("productId") Long productId) {
		service.removeFromCart(customerId, productId);
		return ResponseEntity.ok("Removed from cart!");
	}

	@Operation(
		summary = "Clear cart",
		description = "Remove all items from the customer's shopping cart"
	)
	@ApiResponse(responseCode = "200", description = "Cart cleared successfully")
	@ApiResponse(responseCode = "404", description = "Customer not found")
	@DeleteMapping("/clear")
	public ResponseEntity<String> clearCart(
			@Parameter(description = "ID of the customer", required = true, example = "1")
			@PathVariable("customerId") Long customerId) {
		service.clearCart(customerId);
		return ResponseEntity.ok("Cart cleared!");
	}
}