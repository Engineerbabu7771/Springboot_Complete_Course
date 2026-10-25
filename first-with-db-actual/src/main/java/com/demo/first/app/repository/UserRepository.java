package com.demo.first.app.repository;

import com.demo.first.app.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Integer> {
    List<User> findByNameIgnoreCaseAndEmailIgnoreCase(String name, String email);

    boolean findByEmail(boolean b);
}
