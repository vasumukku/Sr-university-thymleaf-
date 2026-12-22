package com.example.studentmanagement.controller;


// package com.example.studentmanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.service.StudentService;

@Controller
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/students")
    public String getAllStudents(Model model) {

        model.addAttribute(
            "students",
            studentService.getAllStudents()
        );

        return "students";
    }



@GetMapping("/students/edit/{id}")
public String showEditForm(@PathVariable int id, Model model) {

    Student student = studentService.getStudentById(id);

    model.addAttribute("student", student);

    return "edit-student";
}


@PostMapping("/students/update")
public String updateStudent(@ModelAttribute Student student) {

    studentService.updateStudent(student);

    return "redirect:/students";
}



@GetMapping("/students/delete/{id}")
public String deleteStudent(@PathVariable int id) {

    studentService.deleteStudent(id);

    return "redirect:/students";
}


@GetMapping("/students/new")
public String showAddStudentForm(Model model) {

    model.addAttribute("student", new Student());

    return "add-student";
}

@PostMapping("/students/save")
public String saveStudent(@ModelAttribute Student student) {

    studentService.saveStudent(student);

    return "redirect:/students";
}

}
