package com.udemy.spring3item.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.udemy.spring3item.Entity.Cart;
import com.udemy.spring3item.Entity.Product;
import com.udemy.spring3item.repository.CartRepository;
import com.udemy.spring3item.repository.ProductRepository;

@Service
public class CartService {
	private CartRepository cartRepository;
	private ProductRepository productRepository;
	
	private CartService(CartRepository cartRepository, ProductRepository productRepository) {
		this.cartRepository = cartRepository;
		this.productRepository = productRepository;
	}
	
	public List<Cart> getAllCart(){
		return cartRepository.findAll();
	}
	
	public void addCartItem(Long productId) {
		Optional<Cart> cartItem = cartRepository.findByProductId(productId);
		// カート内に同じIDの商品があれば数を追加する
		if(cartItem.isPresent()) {
			Cart item = cartItem.get();
			item.setQuantity(item.getQuantity() + 1);
			cartRepository.save(item);
		}else {
			//カート内に同じIDの商品がなければ商品ごと追加する
			Product product = productRepository.findById(productId).orElseThrow(
					() -> new RuntimeException("商品情報がありません。"));
			Cart newItem = new Cart(product, 1);
			cartRepository.save(newItem);
		}
		
	}
	
	public void updateCartItemQuantity(Long id, Integer quantity) {
	    cartRepository.findById(id).ifPresent(cart -> {
	        cart.setQuantity(quantity);
	        cartRepository.save(cart); // データベースを更新
	    });
	}
	
	public void deleteCart(Long cartId) {
		cartRepository.deleteById(cartId);
	}
	
	public void purchaseCart() {
		System.out.println("商品を購入しました");
		// カート情報を全件取得
		List<Cart> cartList = getAllCart();
		// カート情報をコンソール画面に表示
		double totalPrice = 0;
		for(Cart cart: cartList) {
			Product product = cart.getProduct();
			int quantity = cart.getQuantity();
			double total = quantity * product.getPrice();
			totalPrice += total;
			System.out.println("商品名：" + product.getName() + ",個数："+ quantity + ",値段：" + total);
		}
		System.out.println("合計金額" + totalPrice);
		// カート情報リセット
		cartRepository.deleteAll();
	}
	
}
