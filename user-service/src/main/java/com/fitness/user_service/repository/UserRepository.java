package com.fitness.user_service.repository;

import com.fitness.user_service.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository      // Created this as a Bean for IoC Container
public interface UserRepository extends JpaRepository<User, String> {

    boolean existsByEmail(String email);
}
