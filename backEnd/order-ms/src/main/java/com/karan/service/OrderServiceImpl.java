package com.karan.service;

import lombok.AllArgsConstructor;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.karan.mapper.OrderMapper;
import com.karan.model.dto.OrderDTO;
import com.karan.model.dto.OrderDTOFromFE;
import com.karan.model.dto.UserDTO;
import com.karan.model.entity.Order;
import com.karan.repository.OrderRepo;

@AllArgsConstructor
@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepo orderRepo;
    private final OrderMapper orderMapper;
    private final RestTemplate restTemplate;
    private final SequenceGenerator sequenceGenerator;

    @Override
    public OrderDTO saveOrderInDb(OrderDTOFromFE orderDetails) {
        Long newOrderID = sequenceGenerator.generateNextOrderId();
        UserDTO userDTO = fetchUserDetailsFromUserId(orderDetails.getUserId());
        Order orderToBeSaved = new Order(
                newOrderID,
                orderDetails.getFoodItemsList(),
                orderDetails.getRestaurant(),
                userDTO
        );
        orderRepo.save(orderToBeSaved);
        return orderMapper.mapOrderToOrderDto(orderToBeSaved);
    }

    @Override
    public OrderDTO fetchOrderById(Long orderId) {
        Optional<Order> order = orderRepo.findById(orderId);
        if (order.isPresent()) {
            return orderMapper.mapOrderToOrderDto(order.get());
        }
        return null;
    }

    @Override
    public List<OrderDTO> fetchAllOrders() {
        return orderRepo.findAll()
                .stream()
                .map(orderMapper::mapOrderToOrderDto)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteOrder(Long orderId) {
        orderRepo.deleteById(orderId);
    }

    private UserDTO fetchUserDetailsFromUserId(Long userId) {
        return restTemplate.getForObject(
                "http://USER-SERVICE/api/v1/user/fetchUserById/" + userId,
                UserDTO.class
        );
    }
}
