package com.example.TodoApplication.repository;

import com.example.TodoApplication.model.TaskModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepo extends JpaRepository<TaskModel,Integer> {
    List<TaskModel> findByUserEmail(String userEmail);

}
