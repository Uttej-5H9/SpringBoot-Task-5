package SpringBoot.Task_5.service;

import SpringBoot.Task_5.Entities.Order;
import SpringBoot.Task_5.repositories.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Pageable;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    public Page<Order> getOrdersWithPagination(String productName, Pageable pageable) {
        return orderRepository.findByProductNameContaining(productName, pageable);
    }
}