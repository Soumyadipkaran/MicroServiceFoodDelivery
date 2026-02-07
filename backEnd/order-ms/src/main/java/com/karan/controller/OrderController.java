package com.karan.controller;

import lombok.AllArgsConstructor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.karan.model.dto.OrderDTO;
import com.karan.model.dto.OrderDTOFromFE;
import com.karan.service.OrderService;

@CrossOrigin
@AllArgsConstructor
@RestController
@RequestMapping("/api/v1/order")
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/saveOrder")
    public ResponseEntity<OrderDTO> saveOrder(@RequestBody OrderDTOFromFE orderDetails){
        OrderDTO orderSavedInDB = orderService.saveOrderInDb(orderDetails);
        return new ResponseEntity<>(orderSavedInDB, HttpStatus.CREATED);
    }

    @GetMapping("/fetchById/{orderId}")
    public ResponseEntity<OrderDTO> fetchOrderById(@PathVariable Long orderId){
        OrderDTO orderDTO = orderService.fetchOrderById(orderId);
        return new ResponseEntity<>(orderDTO, HttpStatus.OK);
    }

    @GetMapping("/fetchAll")
    public ResponseEntity<List<OrderDTO>> fetchAllOrders(){
        List<OrderDTO> list = orderService.fetchAllOrders();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{orderId}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long orderId){
        orderService.deleteOrder(orderId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
