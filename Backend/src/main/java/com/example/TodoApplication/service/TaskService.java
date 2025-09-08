package com.example.TodoApplication.service;

import com.example.TodoApplication.model.TaskModel;
import com.example.TodoApplication.repository.TaskRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TaskService {

    @Autowired
    private TaskRepo repo;


    //Get Task List
    public ResponseEntity<List<TaskModel>> getTask() {

        return ResponseEntity.status(HttpStatus.OK).body(repo.findAll());
    }

    //Add Task to List
    public ResponseEntity<?> addTask(TaskModel taskModel){
        repo.save(taskModel);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body("Successfully Added the Task");
    }


    public ResponseEntity<?> updateTask(TaskModel taskModel) {
        repo.save(taskModel);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body("Successfully Updated the Product");
    }

    public ResponseEntity<?> deleteTask(int id) {
        if(repo.findById(id).orElse(null) != null){
            repo.deleteById(id);
            return ResponseEntity.status(HttpStatus.OK).body("Successfully Deleted The Task");
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Something went Wrong");

    }
}
