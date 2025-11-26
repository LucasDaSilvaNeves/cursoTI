package com.example.courses.controller.web;

import com.example.courses.model.Course;
import com.example.courses.service.CourseService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class WebController {
    private final CourseService service;
    public WebController(CourseService service) { this.service = service; }

    @GetMapping({"/", "/courses"})
    public String index(Model model) {
        model.addAttribute("courses", service.findAll());
        return "public/index";
    }

    @GetMapping("/courses/{id}")
    public String details(@PathVariable Long id, Model model) {
        var c = service.findById(id);
        if (c.isEmpty()) return "redirect:/courses";
        model.addAttribute("course", c.get());
        return "public/details";
    }
}
