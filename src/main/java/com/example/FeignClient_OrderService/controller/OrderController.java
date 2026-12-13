package com.example.FeignClient_OrderService.controller;

import com.example.FeignClient_OrderService.service.OrderService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/order")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }


    @PostMapping("/{productId}")
    public  String placeOrder(@PathVariable Long productId){
        return this.orderService.placeOrder(productId);
    }



}
