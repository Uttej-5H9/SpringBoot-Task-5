package SpringBoot.Task_5.repositories;

import SpringBoot.Task_5.Entities.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
    Page<Order> findByProductNameContaining(String productName, Pageable pageable);
}
