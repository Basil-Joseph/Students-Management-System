
package com.classManager.students.Controller;

import com.classManager.students.Entity.Student;
import com.classManager.students.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import java.util.Optional;

@Controller
public class StudentController {

    @Autowired
    private StudentService service;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("students", service.getAll());
        return "students";
    }

    @PostMapping("/students/save")
    public String save(Student student) {
        service.save(student);
        return "redirect:/";
    }

    @GetMapping("/students/find")
    public String find(@RequestParam int roll, Model model) {
        Optional<Student> student = service.getByRoll(roll);
        model.addAttribute("students", student.isPresent() ?
                java.util.List.of(student.get()) : java.util.List.of());
        return "students";
    }

    @GetMapping("/students/delete")
    public String delete(@RequestParam int roll) {
        service.delete(roll);
        return "redirect:/";
    }
}
