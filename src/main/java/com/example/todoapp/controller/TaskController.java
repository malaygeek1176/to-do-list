package com.example.todoapp.controller;

import com.example.todoapp.entity.Task;
import com.example.todoapp.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service){
        this.service = service;
    }

    //create task
    @PostMapping
    public Task createTask(@Valid @RequestBody Task task){
        return service.createTask(task);
    }

    //get all task
    @GetMapping
    public List<Task> getAllTasks(){
        return service.getAllTasks();
    }

    //get task by id
    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Long id){
        return service.getTaskById(id);
    }

    //update task
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id,@Valid @RequestBody Task task){
        return service.updateTask(id, task);
    }

    //delete task
    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable Long id){
        service.deleteTask(id);
        return "Task Deleted Successfully";
    }
}
