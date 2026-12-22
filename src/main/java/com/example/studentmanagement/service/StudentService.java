package com.example.studentmanagement.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.repository.StudentRepository;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    
    //Get all students 
    public  List<Student> getAllStudents(){
        return studentRepository.findAll();
        
    }


    public Student saveStudent(Student student){
        return studentRepository.save(student); 

    }
    
     public Student getStudentById(int id) {
        return studentRepository.findById(id).orElse(null);
    }


public Student updateStudent(Student student) {
    return studentRepository.save(student);
}



public void deleteStudent(int id) {
    studentRepository.deleteById(id);
}


}
