package com.animaliCoding.toDoList.controller;

import com.animaliCoding.toDoList.dao.TaskDAOImplementation;
import com.animaliCoding.toDoList.entity.Task;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tasks")
public class TaskMvcController {

    private TaskDAOImplementation taskDAOImplementation;

    @Autowired
    public TaskMvcController(TaskDAOImplementation taskDAOImplementation) {
        this.taskDAOImplementation = taskDAOImplementation;
    }

    // LISTA
    @GetMapping
    public String showTasks(Model model) {
        model.addAttribute("tasks", taskDAOImplementation.getAllTasks());
        return "tasks";
    }

    // FORMULARZ DODAWANIA
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("task", new Task());
        return "task-form";
    }

    // ZAPIS
    @PostMapping("/save")
    public String saveTask(@ModelAttribute("task") Task task) {
        taskDAOImplementation.addTask(task);
        return "redirect:/tasks";
    }

    // USUWANIE
    @GetMapping("/delete")
    public String deleteTask(@RequestParam("id") long id) {
        taskDAOImplementation.deleteTaskById(id);
        return "redirect:/tasks";
    }

    // EDYCJA
    @GetMapping("/edit")
    public String editTask(@RequestParam("id") long id, Model model) {
        model.addAttribute("task", taskDAOImplementation.findTaskById(id));
        return "task-form";
    }
}
