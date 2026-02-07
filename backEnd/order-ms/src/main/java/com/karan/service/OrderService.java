package com.karan.service;

import java.util.List;

import com.karan.model.dto.OrderDTO;
import com.karan.model.dto.OrderDTOFromFE;

public interface OrderService {

    OrderDTO saveOrderInDb(OrderDTOFromFE orderDetails);

    OrderDTO fetchOrderById(Long orderId);

    List<OrderDTO> fetchAllOrders();

    void deleteOrder(Long orderId);
}
