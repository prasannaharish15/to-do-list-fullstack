package com.example.TodoApplication.controller;

import com.example.TodoApplication.model.TaskModel;
import com.example.TodoApplication.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TaskController {

    @Autowired
    TaskService service;

    @GetMapping("/tasks")
    public ResponseEntity<List<TaskModel>> getTasks(){
        return service.getTask();
    }

    @PostMapping("/tasks")
    public ResponseEntity<?> addTask(@RequestBody TaskModel taskModel){
        return service.addTask(taskModel);
    }

    @PutMapping("/tasks")
    public ResponseEntity<?> updateTask(@RequestBody TaskModel taskModel){
        return service.updateTask(taskModel);
    }

    @DeleteMapping("/tasks/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable int id){
        return service.deleteTask(id);
    }


}
