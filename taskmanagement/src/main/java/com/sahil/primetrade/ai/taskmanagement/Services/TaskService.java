package com.sahil.primetrade.ai.taskmanagement.Services;

import com.sahil.primetrade.ai.taskmanagement.Entity.Task;
import com.sahil.primetrade.ai.taskmanagement.Repository.TaskRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class TaskService {
    private final TaskRepo taskRepo;
    public List<Task> getAllTasks(){
        return taskRepo.findAll();
    }
}
