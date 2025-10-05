package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.model.Teacher;
import com.example.demo.repo.TeacherRepository;

@Controller
@RequestMapping("/teacher")
public class TeacherController {

    private final TeacherRepository teacherRepo;

    public TeacherController(TeacherRepository teacherRepo) {
        this.teacherRepo = teacherRepo;
    }

    @GetMapping
    public String listTeachers(Model model) {
        model.addAttribute("teachers", teacherRepo.findAll());
        return "teacher";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("teachers", new Teacher());
        return "add-teacher";
    }

    @PostMapping("/add")
    public String saveTeacher(@ModelAttribute Teacher teacher) {
        teacherRepo.save(teacher);
        return "redirect:/teacher";
    }

    @GetMapping("/delete/{id}")
    public String deleteTeacher(@PathVariable Long id) {
        teacherRepo.deleteById(id);
        return "redirect:/teacher";
    }
}
