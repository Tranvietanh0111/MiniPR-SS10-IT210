package org.example.project_base_spring_mvc.controller;

import jakarta.validation.Valid;
import org.example.project_base_spring_mvc.model.TaskItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
public class TaskController {

    private List<TaskItem> tasks = new ArrayList<>();

    // Ìd tự tăng
    private int currentId = 1;
    // Khởi tạo Mock data
    public TaskController() {
        tasks.add(new TaskItem(String.valueOf(currentId++), "Hoàn thiện Spring MVC", LocalDate.now().plusDays(2), "HIGH"));
        tasks.add(new TaskItem(String.valueOf(currentId++), "Làm bài tập Web", LocalDate.now().plusDays(4), "MEDIUM"));
    }
    // Hiển thị danh sách công việc
    @GetMapping("/tasks")
    public String listTasks(Model model) {
        model.addAttribute("tasks", tasks);
        return "task-list";
    }
    // Mở Form thêm mới
    @GetMapping("/tasks/new")
    public String showForm(Model model) {
        model.addAttribute("taskItem", new TaskItem());
        return "task-form";
    }
    // Xử lý Form Submit & Validation
    @PostMapping("/tasks")
    public String saveTask(@Valid @ModelAttribute("taskItem") TaskItem taskItem, BindingResult result) {
        // Nếu có lỗi, trả lại trang form
        if (result.hasErrors()) {
            return "task-form";
        }
        // Nếu hợp lệ, gán ID tự động
        taskItem.setId(String.valueOf(currentId++));
        tasks.add(taskItem);
        return "redirect:/tasks";
    }
}