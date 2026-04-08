package com.restaurant.bai5.Controller;


import com.restaurant.bai5.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestController("OdreControllb5")
@RequestMapping("/bai5/orders")
public class OrderController {

    private final OrderService orderService;

    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/{id}")
    public String viewOrder(@PathVariable("id") Long id) {
        return orderService.getOrder(id);
    }

    @PostMapping("/create")
    public String create(@RequestParam Long id) {
        return orderService.createOrder(id);
    }

    @DeleteMapping("/cancel/{id}")
    public String cancel(@PathVariable Long id) {
        return orderService.cancelOrder(id);
    }


    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public String handleTypeMismatch() {
        return "LỖI HỆ THỐNG: ID đơn hàng phải là một con số (Ví dụ: 1, 2, 3). Vui lòng kiểm tra lại!";
    }
}