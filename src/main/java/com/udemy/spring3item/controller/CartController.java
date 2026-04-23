package com.udemy.spring3item.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.udemy.spring3item.Entity.Cart;
import com.udemy.spring3item.service.CartService;

@RestController
@RequestMapping("/cart")
public class CartController {
	private CartService cartService;
	
	private CartController(CartService cartService) {
		this.cartService = cartService;
	}
	
	@GetMapping
	public List<Cart> getAllCart(){
		return cartService.getAllCart();
	}
	
	@PostMapping("/{productId}")
	public void addCartItem(@PathVariable Long productId) {
		cartService.addCartItem(productId);
	}
	
	@PutMapping
	public void updateCart(@RequestBody Map<String, Object> payload) {
	    // JSの JSON.stringify から送られた値を取り出す
	    Long id = Long.valueOf(payload.get("id").toString());
	    Integer quantity = Integer.valueOf(payload.get("quantity").toString());
	    
	    // Serviceを呼んでDBを更新
	    cartService.updateCartItemQuantity(id, quantity);
	}
	
	@DeleteMapping("/{cartId}")
	public void deleteCart(@PathVariable Long cartId) {
		cartService.deleteCart(cartId);
	}
	
	@PostMapping("/purchase")
	public void purchaseCartItem() {
		cartService.purchaseCart();
	}
}
