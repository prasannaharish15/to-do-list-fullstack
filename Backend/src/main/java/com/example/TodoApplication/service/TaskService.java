package com.example.TodoApplication.service;

import com.example.TodoApplication.model.TaskModel;
import com.example.TodoApplication.repository.TaskRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TaskService {

    @Autowired
    private TaskRepo repo;

    private String getUserEmail() {
        return (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }


    //Get Task List
    public ResponseEntity<List<TaskModel>> getTask() {
        String email=getUserEmail();

        return ResponseEntity.status(HttpStatus.OK).body(repo.findByUserEmail(email));
    }

    //Add Task to List
    public ResponseEntity<?> addTask(TaskModel taskModel){
        taskModel.setUserEmail(getUserEmail());
        repo.save(taskModel);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body("Successfully Added the Task");
    }


    public ResponseEntity<?> updateTask(TaskModel taskModel) {
        String email = getUserEmail();
        TaskModel existingTask = repo.findById(taskModel.getId())
                .orElseThrow(() -> new RuntimeException("Task not found"));

        if (!existingTask.getUserEmail().equals(email)) {
            return ResponseEntity.status(403).body("You are not authorized to update this task");
        }

        existingTask.setTitle(taskModel.getTitle());
        existingTask.setDescription(taskModel.getDescription());
        existingTask.setCategory(taskModel.getCategory());
        existingTask.setDueDate(taskModel.getDueDate());
        existingTask.setDueTime(taskModel.getDueTime());
        existingTask.setCompleted(taskModel.isCompleted());

        repo.save(existingTask);
        return ResponseEntity.ok(existingTask);
    }

    public ResponseEntity<?> deleteTask(int id) {
        String email = getUserEmail();
        TaskModel existingTask = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        if (!existingTask.getUserEmail().equals(email)) {
            return ResponseEntity.status(403).body("You are not authorized to delete this task");
        }

        repo.delete(existingTask);
        return ResponseEntity.ok("Task deleted successfully");

    }
}
