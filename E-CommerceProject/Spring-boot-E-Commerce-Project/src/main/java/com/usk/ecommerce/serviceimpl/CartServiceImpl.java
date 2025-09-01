package com.usk.ecommerce.serviceimpl;

import com.usk.ecommerce.dto.AddToCartRequest;
import com.usk.ecommerce.dto.CartItemResponse;
import com.usk.ecommerce.dto.CartResponse;
import com.usk.ecommerce.entity.Cart;
import com.usk.ecommerce.entity.CartItem;
import com.usk.ecommerce.entity.Product;
import com.usk.ecommerce.entity.User;
import com.usk.ecommerce.exception.*;
import com.usk.ecommerce.repository.CartItemRepository;
import com.usk.ecommerce.repository.CartRepository;
import com.usk.ecommerce.repository.ProductRepository;
import com.usk.ecommerce.repository.UserRepository;
import com.usk.ecommerce.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private CartItemRepository cartItemRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CartRepository cartRepository;

    @Override
    public Cart getOrCreateCart(String userId) {
        User user = userRepository.findById(userId).
                orElseThrow(() ->new UserNotFoundException("user not found with give User ID: "+userId));

        return cartRepository.findByUserId(userId)
                .orElseGet(()->
                {
                    Cart cart= new Cart(user);
                    user.setCart(cart);
                    return cartRepository.save(cart);
                });
    }

    @Override
    public CartItem addProductToCart(String userId, AddToCartRequest request) {
        Cart cart = getOrCreateCart(userId);

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new ProductNotFoundException("Product not found with ID"));

        if (product.getStockQuantity() < request.getQuantity()) {
            throw new InsufficientStockException("Product stock is not available");
        }

        Optional<CartItem> existingCartItem = cartItemRepository.findByCartIdAndProductId(cart.getId(), request.getProductId());
        CartItem cartItem;

        if (existingCartItem.isPresent()) {
            cartItem = existingCartItem.get();
            int newQuantity = cartItem.getQuantity() + request.getQuantity();

            if (product.getStockQuantity() < newQuantity) {
                throw new InsufficientStockException("Not enough stock for the updated quantity");
            }

            cartItem.setQuantity(newQuantity);
        } else {
            cartItem = new CartItem(cart, product, request.getQuantity(), product.getPrice());
            cartItem = cartItemRepository.save(cartItem);
            cart.addCartItem(cartItem);
            cartRepository.save(cart);
        }

//        product.setStockQuantity(product.getStockQuantity() - request.getQuantity());
//        productRepository.save(product);

        return cartItem;
    }


    @Override
    public CartResponse getCartDetails(String userId) {
    Cart cart = cartRepository.findByUserId(userId).orElseThrow(()->
            new CartNotFoundException("cart not found for given user"));
        List<CartItemResponse> itemResponses = cart.getCartItems().stream()
                .map(item ->
                        new CartItemResponse(
                                item.getId(),
                                item.getProduct().getId(),
                                item.getProduct().getProductName(),
                                item.getProduct().getPrice(),
                                item.getPriceAtAddToCart(),
                                item.getQuantity(),
                                (item.getProduct().getPrice()* item.getQuantity())
                        )).collect(Collectors.toList());

       Double totalAmount= itemResponses.stream().mapToDouble(CartItemResponse::getSubTotal).sum();
        return new CartResponse(cart.getId(),userId,itemResponses,totalAmount);
    }

        @Override
        public CartItem updateCartItemQuantity(String userId, String cartItemId, int quantity) {
            if (quantity <= 0) {
                throw new IllegalArgumentException("New quantity must be positive");
            }
            CartItem cartItem = cartItemRepository.findById(cartItemId)
                    .orElseThrow(() -> new CartNotFoundException("Cart item not found with ID"));

            Product product = cartItem.getProduct();

            if (product.getStockQuantity() < quantity) {
                throw new InsufficientStockException("Not enough stock available for this product");
            }

            cartItem.setQuantity(quantity);
            return cartItemRepository.save(cartItem);
        }

    @Override
    public void removeProductFromCart(String userId, String cartItemId) {
        Cart cart = cartRepository.findByUserId(userId).orElseThrow(()->
                new CartNotFoundException("cart not found for given user"));

        CartItem cartItem = cartItemRepository.findById(cartItemId).orElseThrow(()->
                new CartItemNotFoundException("Cart item not found with ID")
        );

        if(!cartItem.getCart().getId().equals(cart.getId())){
            throw new IllegalArgumentException("Cart item does belong to user");
        }
        cart.removeCartItem(cartItem);
        cartItemRepository.delete(cartItem);
    }

    @Override
    public void clearCart(String userID) {
        Cart cart = cartRepository.findByUserId(userID).orElseThrow(()->
                new CartNotFoundException("cart not found for given user"));
        cart.getCartItems().clear();
        cartRepository.save(cart);
    }

}
