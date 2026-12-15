package com.company.onlineschool.controller;

import com.company.onlineschool.dto.StudentRequest;
import com.company.onlineschool.entity.Student;
import com.company.onlineschool.service.SchoolService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final SchoolService schoolService;

    public StudentController(SchoolService schoolService) {
        this.schoolService = schoolService;
    }

    @PostMapping("/{courseId}")
    public ResponseEntity<Student> createStudent(@PathVariable Long courseId, @Valid @RequestBody StudentRequest studentRequest){
        Student student= schoolService.createStudent(courseId,studentRequest);
        return  ResponseEntity.status(HttpStatus.CREATED).body(student);
    }

    @GetMapping("/{studentId}")
    public ResponseEntity<Student> getStudent(@PathVariable Long studentId){
        Student student= schoolService.getStudent(studentId);
        return ResponseEntity.status(HttpStatus.OK).body(student);
    }
}
