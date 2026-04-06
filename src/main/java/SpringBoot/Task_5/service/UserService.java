package SpringBoot.Task_5.service;

import SpringBoot.Task_5.Entities.User;
import SpringBoot.Task_5.repositories.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;


@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public Page<User> getUsersWithPagination(String name, String email, Pageable pageable) {
        return userRepository.findByNameContainingOrEmailContaining(name, email, pageable);
    }
}
