package com.example.demo.service;

import com.example.demo.entity.Task;
import com.example.demo.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    @Autowired
    private TaskRepository repository;

    public List<Task> getAllTasks() {
        return repository.findAll();
    }

    public Task getTaskById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteTask(Long id) {
        repository.deleteById(id);
    }

    public List<Task> searchTasks(String keyword) {
    return repository.findByTitleContainingIgnoreCase(keyword);
}

    public Task saveTask(Task task) {

        String title = task.getTitle().toLowerCase();

        // AI Priority Prediction
        if(title.contains("project")
                || title.contains("exam")
                || title.contains("deadline")
                || title.contains("urgent")) {

            task.setPriority("High");

        } else if(title.contains("assignment")
                || title.contains("meeting")) {

            task.setPriority("Medium");

        } else {

            task.setPriority("Low");
        }

        // AI Category Prediction
        if(title.contains("project")) {

            task.setCategory("Work");

        } else if(title.contains("exam")) {

            task.setCategory("Study");

        } else if(title.contains("shopping")) {

            task.setCategory("Personal");

        } else {

            task.setCategory("General");
        }

        return repository.save(task);
    }
}