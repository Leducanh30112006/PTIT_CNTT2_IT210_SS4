package com.restaurant.bai5.Repository;

import org.springframework.stereotype.Repository;
import java.util.HashMap;
import java.util.Map;

@Repository("OrderRepositoryb5")
public class OrderRepository {

    private Map<Long, String> database = new HashMap<>();

    public String findById(Long id) {
        return database.getOrDefault(id, "Không tìm thấy đơn hàng");
    }

    public void save(Long id, String detail) {
        database.put(id, detail);
    }

    public void delete(Long id) {
        database.remove(id);
    }
}