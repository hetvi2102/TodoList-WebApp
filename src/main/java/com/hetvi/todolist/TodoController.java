
package com.hetvi.todolist;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@Controller
public class TodoController {

    private List<String> tasks = new ArrayList<>();

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("tasks", tasks);
        return "index";
    }

    @PostMapping("/add")
    public String addTask(@RequestParam String task) {
        if (task != null && !task.trim().isEmpty()) {
            tasks.add(task.trim());
        }
        return "redirect:/";
    }

    @GetMapping("/complete/{index}")
    public String completeTask(@PathVariable int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.set(index, "✓ " + tasks.get(index));
        }
        return "redirect:/";
    }

    @GetMapping("/delete/{index}")
    public String deleteTask(@PathVariable int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.remove(index);
        }
        return "redirect:/";
    }
}
