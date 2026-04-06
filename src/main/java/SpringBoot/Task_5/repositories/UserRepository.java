package SpringBoot.Task_5.repositories;

import SpringBoot.Task_5.Entities.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    Page<User> findByNameContainingOrEmailContaining(String name, String email, Pageable pageable);
}