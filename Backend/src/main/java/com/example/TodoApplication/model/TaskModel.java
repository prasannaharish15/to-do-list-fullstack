package com.example.TodoApplication.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class TaskModel {

    @Id
    private int id;
    private int userId;
    private String title;
    private String decription;
    private String category;
    private LocalDate dueDate;
    private LocalTime dueTime;
    private boolean isCompleted;


}



