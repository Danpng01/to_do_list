package com.test.to_do_list;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.util.List;

@Controller
public class ToDoController {
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("user", "Daniel Png");
        model.addAttribute("date", LocalDate.now());
        return "index";
    }
}
