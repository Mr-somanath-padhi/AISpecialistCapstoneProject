package com.capstone.ebookstore.service;

import com.capstone.ebookstore.dto.order.*;
import com.capstone.ebookstore.entity.*;
import com.capstone.ebookstore.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final CartItemRepository cartRepository;
    private final UserRepository userRepository;

    @Transactional
    public void buyAgain(
            Long userId,
            Long orderId){

        Order order =
                orderRepository.findById(orderId)
                        .orElseThrow();

        for(OrderItem item :
                order.getItems()){

            CartItem cart =
                    CartItem.builder()

                            .user(order.getUser())

                            .book(item.getBook())

                            .quantity(
                                    item.getQuantity()
                            )

                            .build();

            cartRepository.save(cart);
        }
    }

    @Transactional
    public OrderResponse placeOrder(
            Long userId,
            Integer rewardPoints) {

        User user =
                userRepository.findById(userId)
                        .orElseThrow();

        List<CartItem> cart =
                cartRepository.findByUserId(userId);

        BigDecimal total =
                BigDecimal.ZERO;

        Order order = new Order();

        order.setUser(user);
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(OrderStatus.CREATED);

        orderRepository.save(order);

        for(CartItem item : cart){

            OrderItem oi =
                    OrderItem.builder()
                            .order(order)
                            .book(item.getBook())
                            .quantity(item.getQuantity())
                            .price(
                                    item.getBook()
                                            .getPrice()
                            )
                            .build();

            orderItemRepository.save(oi);

            total =
                    total.add(
                            oi.getPrice()
                                    .multiply(
                                            BigDecimal.valueOf(
                                                    oi.getQuantity()
                                            )
                                    )
                    );
        }

        if(rewardPoints != null &&
                rewardPoints > 0){

            total =
                    total.subtract(
                            BigDecimal.valueOf(
                                    rewardPoints
                            )
                    );

            user.setRewardPoints(
                    user.getRewardPoints()
                            - rewardPoints
            );
        }

        order.setTotalAmount(total);

        orderRepository.save(order);

        user.setRewardPoints(
                user.getRewardPoints()
                        + total.divide(
                        BigDecimal.TEN
                ).intValue()
        );

        userRepository.save(user);

        cartRepository.deleteByUserId(
                userId
        );

        return map(order);
    }

    public List<OrderResponse> history(
            Long userId){

        return orderRepository
                .findByUserIdOrderByOrderDateDesc(
                        userId
                )
                .stream()
                .map(this::map)
                .toList();
    }

    private OrderResponse map(
            Order order){

        return OrderResponse.builder()

                .orderId(order.getId())

                .orderDate(
                        order.getOrderDate()
                )

                .status(
                        order.getStatus().name()
                )

                .totalAmount(
                        order.getTotalAmount()
                )

                .items(
                        order.getItems()
                                .stream()
                                .map(i ->
                                        OrderItemResponse
                                                .builder()
                                                .title(
                                                        i.getBook()
                                                                .getTitle()
                                                )
                                                .price(
                                                        i.getPrice()
                                                )
                                                .quantity(
                                                        i.getQuantity()
                                                )
                                                .build()
                                )
                                .toList()
                )

                .build();
    }
}