package com.sahil.primetrade.ai.taskmanagement.Controller;

import com.sahil.primetrade.ai.taskmanagement.Entity.Task;
import com.sahil.primetrade.ai.taskmanagement.Services.TaskService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/admin")
@AllArgsConstructor
public class AdminController {
    private final TaskService taskService;
    @GetMapping("/get/tasks")
    public ResponseEntity<List<Task>> getAllTask(){
            List<Task> tasks = taskService.getAllTasks();
            return ResponseEntity.ok(tasks);
    }
}
