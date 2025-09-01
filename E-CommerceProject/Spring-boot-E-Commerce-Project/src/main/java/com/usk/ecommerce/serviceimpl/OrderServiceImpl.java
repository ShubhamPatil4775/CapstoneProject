package com.usk.ecommerce.serviceimpl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.usk.ecommerce.dto.*;
import com.usk.ecommerce.entity.*;
import com.usk.ecommerce.event.OrderPlaceEvent;
import com.usk.ecommerce.exception.*;
import com.usk.ecommerce.repository.*;
import com.usk.ecommerce.service.BankAccountService;
import com.usk.ecommerce.service.CartService;
import com.usk.ecommerce.service.OrderService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private OrderItemRepository orderItemRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private CartRepository cartRepository;
    @Autowired
    private BankAccountService bankAccountService;
    @Autowired
    private CartService cartService;
    @Autowired
    private CartItemRepository cartItemRepository;
    @Autowired
    private ProductRepository productRepository;

    @Value("${ecommerce.toAccount}")
    private String toAccountNo;

    @Autowired
    private KafkaTemplate<String , Object> kafkaTemplate;

    private static final String Topic = "order-event";

@Override
public OrderResponse placeOrder(String userId, PlaceOrderRequest request) throws JsonProcessingException {
    User user = userRepository.findById(userId)
            .orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));

    String accountNo = request.getAccountNo();
    if (accountNo == null || accountNo.isEmpty()) {
        throw new AccountNumberRequiredException("Account number is required to place an order");
    }

    CartResponse cartDetails = cartService.getCartDetails(userId);
    if (cartDetails.getItems().isEmpty()) {
        throw new IllegalArgumentException("Cannot place an order with an empty cart");
    }

    double totalAmount = cartDetails.getTotalAmount();

    Order order = new Order(
            user,
            totalAmount,
            request.getDeliveryAddress(),
            request.getDeliveryContactNo(),
            request.getPaymentMethod()
    );
    order.setOrderStatus(OrderStatus.PENDING);
    order = orderRepository.save(order);


    List<OrderItem> orderItems = new ArrayList<>();
    for (CartItemResponse cartItemResponse : cartDetails.getItems()) {

        CartItem cartItem = cartItemRepository.findById(cartItemResponse.getCartItemId())
                .orElseThrow(() -> new CartItemNotFoundException("Cart item not found"));

        Product product = cartItem.getProduct();

        if (product.getStockQuantity() < cartItem.getQuantity()) {
            throw new InsufficientStockException("Insufficient stock for product: " + product.getProductName());
        }

        product.setStockQuantity(product.getStockQuantity() - cartItem.getQuantity());
        productRepository.save(product);


        OrderItem orderItem = new OrderItem(
                order,
                product,
                cartItem.getQuantity(),
                cartItem.getPriceAtAddToCart()
        );
        orderItems.add(orderItemRepository.save(orderItem));
    }

    order.setOrderItems(orderItems);
    order.setOrderStatus(OrderStatus.DONE);
    orderRepository.save(order);

   bankAccountService.debit(accountNo, toAccountNo, totalAmount);

    cartService.clearCart(userId);
    OrderPlaceEvent orderPlaceEvent=new OrderPlaceEvent(
            order.getId(),
            request.getDeliveryAddress(),
            request.getDeliveryContactNo()
    );

    ObjectMapper mapper = new ObjectMapper();
    String json = mapper.writeValueAsString(orderPlaceEvent);

    kafkaTemplate.send(Topic,json);

    return mapToOrderResponse(order);

}

    @Override
    public List<OrderResponse> getOrderByUserId(String userId) {
        User user= userRepository.findById(userId).orElseThrow(()->
                new UserNotFoundException("user not found with id"));
        List<Order> orders = orderRepository.findByUser(user);
        return orders.stream()
                .map(this::mapToOrderResponse)
                .collect(Collectors.toList());
    }

    @Override
    public OrderResponse getOrderById(String userId, String orderId) {
        User user= userRepository.findById(userId).orElseThrow(()->
                new UserNotFoundException("user not found with id"));
        Order order = orderRepository.findByIdAndUser(orderId,user).orElseThrow(()->
                new OrderNotFoundException("Order does not belong to user"));
        return mapToOrderResponse(order);
    }
    public OrderResponse mapToOrderResponse(Order order) {
        List<OrderItemResponse> itemResponses = order.getOrderItems()
                .stream()
                .map(item -> new OrderItemResponse(
                        item.getId(),
                        item.getProduct().getId(),
                        item.getProduct().getProductName(),
                        item.getPurchasePrice(),
                        item.getQuantity(),
                        item.getPurchasePrice() * item.getQuantity()
                ))
                .collect(Collectors.toList());

        String userId = (order.getUser() != null) ? order.getUser().getId() : null;

        return new OrderResponse(
                order.getId(),
                userId,
                order.getOrderDate(),
                order.getAmount(),
                order.getOrderStatus(),
                order.getAddress(),
                order.getContactNo(),
                order.getPaymentMode(),
                order.getTransactionId(),
                itemResponses
        );
    }


}
