package com.example.todoapp.service;


import com.example.todoapp.entity.Task;
import com.example.todoapp.exception.TaskNotFoundException;
import com.example.todoapp.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    public final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    //create task
    public Task createTask(Task task){
        return repository.save(task);
    }

    //get all task
    public List<Task> getAllTasks(){
        return repository.findAll();
    }

    //get task by id
    public Task getTaskById(Long id){
        return repository.findById(id).orElseThrow(()-> new TaskNotFoundException("Task not found with ID: "+id));
    }

    //update task
    public Task updateTask(Long id, Task updateTask){
        Task task = getTaskById(id);

        task.setTitle(updateTask.getTitle());
        task.setDescription(updateTask.getDescription());
        task.setCompleted(updateTask.isCompleted());

        return repository.save(task);
    }

    //delete task
    public void deleteTask(Long id){
        Task task = getTaskById(id);
        repository.delete(task);
    }
}
