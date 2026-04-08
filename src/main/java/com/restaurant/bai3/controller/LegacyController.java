package com.restaurant.bai3.controller;

import com.restaurant.bai3.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController("legacyControllerBai3")
@RequestMapping("/bai3")
public class LegacyController {

    private final OrderService orderService;

    @Autowired
    public LegacyController(OrderService orderService) {
        this.orderService = orderService;
    }

    /*
     * Lấy thông tin chi tiết đơn hàng theo ID
     * Sử dụng Cách A: @PathVariable để lấy ID từ URI Path
     * URL ví dụ: http://localhost:8080/bai3/orders/5
     */
    @GetMapping("/orders/{id}")
    @ResponseBody
    public String getOrderDetails(@PathVariable("id") Long id) {

        return "Chi tiết đơn hàng số " + id;
    }
}