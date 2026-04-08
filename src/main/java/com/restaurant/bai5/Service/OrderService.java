package com.restaurant.bai5.Service;


import com.restaurant.bai5.Repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("OrderServiceb5")
public class OrderService {
    private final OrderRepository orderRepository;

    @Autowired
    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public String getOrder(Long id) {
        return "Thông tin: " + orderRepository.findById(id);
    }

    public String createOrder(Long id) {
        orderRepository.save(id, "Đơn hàng mới số " + id);
        return "Tạo thành công đơn hàng số: " + id;
    }

    public String cancelOrder(Long id) {
        orderRepository.delete(id);
        return "Đã hủy đơn hàng số: " + id;
    }
}