package com.restaurant.Bai4.controller;

import com.restaurant.Bai4.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

@Controller("LegacyControllerb4")
public class LegacyController {

    @GetMapping("/bai4/products")
    public String getProducts(
            @RequestParam("category") String category,
            @RequestParam("limit") int limit,
            ModelMap model
    ) {
        model.addAttribute("cat", category)
                .addAttribute("lim", limit)
                .addAttribute("msg", "Tìm kiếm thành công!");

        return "productList";
    }
}