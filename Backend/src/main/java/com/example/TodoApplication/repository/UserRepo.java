package com.example.TodoApplication.repository;

import com.example.TodoApplication.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<User,Integer> {


    Optional<User> findByusername(String username);
    Optional<User> findByemail(String email);
}
