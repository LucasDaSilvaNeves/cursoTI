package com.example.courses.controller.web;

import com.example.courses.model.Course;
import com.example.courses.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/courses")
public class AdminController {
    private final CourseService service;
    public AdminController(CourseService service) { this.service = service; }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("courses", service.findAll());
        return "admin/courses-list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("course", new Course());
        return "admin/courses-form";
    }

    @PostMapping
    public String create(@Valid Course course, BindingResult br) {
        if (br.hasErrors()) return "admin/courses-form";
        service.save(course);
        return "redirect:/admin/courses";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        var c = service.findById(id);
        if (c.isEmpty()) return "redirect:/admin/courses";
        model.addAttribute("course", c.get());
        return "admin/courses-form";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @Valid Course course, BindingResult br) {
        if (br.hasErrors()) return "admin/courses-form";
        course.setId(id);
        service.save(course);
        return "redirect:/admin/courses";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/admin/courses";
    }
}
