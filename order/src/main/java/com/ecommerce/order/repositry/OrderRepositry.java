package com.ecommerce.order.repositry;

import com.ecommerce.order.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepositry extends JpaRepository<Order, Long> {
}
