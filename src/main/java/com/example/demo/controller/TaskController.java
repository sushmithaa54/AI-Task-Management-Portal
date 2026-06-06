package com.example.demo.controller;

import com.example.demo.entity.Task;
import com.example.demo.service.TaskService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class TaskController {

    @Autowired
    private TaskService service;

    @GetMapping("/")
    public String home(Model model) {

        List<Task> tasks = service.getAllTasks();

        long completed = tasks.stream()
                .filter(t -> "Completed".equalsIgnoreCase(t.getStatus()))
                .count();

        long pending = tasks.stream()
                .filter(t -> "Pending".equalsIgnoreCase(t.getStatus()))
                .count();

        long inProgress = tasks.stream()
                .filter(t -> "In Progress".equalsIgnoreCase(t.getStatus()))
                .count();

        model.addAttribute("task", new Task());
        model.addAttribute("tasks", tasks);

        model.addAttribute("totalTasks", tasks.size());
        model.addAttribute("completedTasks", completed);
        model.addAttribute("pendingTasks", pending);
        model.addAttribute("inProgressTasks", inProgress);

        return "index";
    }

    @PostMapping("/save")
    public String saveTask(@ModelAttribute Task task) {

        service.saveTask(task);

        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editTask(@PathVariable Long id,
                           Model model) {

        List<Task> tasks = service.getAllTasks();

        long completed = tasks.stream()
                .filter(t -> "Completed".equalsIgnoreCase(t.getStatus()))
                .count();

        long pending = tasks.stream()
                .filter(t -> "Pending".equalsIgnoreCase(t.getStatus()))
                .count();

        long inProgress = tasks.stream()
                .filter(t -> "In Progress".equalsIgnoreCase(t.getStatus()))
                .count();

        model.addAttribute("task",
                service.getTaskById(id));

        model.addAttribute("tasks", tasks);

        model.addAttribute("totalTasks", tasks.size());
        model.addAttribute("completedTasks", completed);
        model.addAttribute("pendingTasks", pending);
        model.addAttribute("inProgressTasks", inProgress);

        return "index";
    }

    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable Long id) {

        service.deleteTask(id);

        return "redirect:/";
    }

    @GetMapping("/search")
    public String search(@RequestParam String keyword,
                         Model model) {

        List<Task> tasks =
                service.searchTasks(keyword);

        long completed = tasks.stream()
                .filter(t -> "Completed".equalsIgnoreCase(t.getStatus()))
                .count();

        long pending = tasks.stream()
                .filter(t -> "Pending".equalsIgnoreCase(t.getStatus()))
                .count();

        long inProgress = tasks.stream()
                .filter(t -> "In Progress".equalsIgnoreCase(t.getStatus()))
                .count();

        model.addAttribute("task", new Task());

        model.addAttribute("tasks", tasks);

        model.addAttribute("totalTasks", tasks.size());
        model.addAttribute("completedTasks", completed);
        model.addAttribute("pendingTasks", pending);
        model.addAttribute("inProgressTasks", inProgress);
        model.addAttribute("completedCount", completed);
        model.addAttribute("pendingCount", pending);
        model.addAttribute("inProgressCount", inProgress);
        return "index";
    }

    @GetMapping("/logout")
    public String logout() {
        return "redirect:/auth/login";
    }
}