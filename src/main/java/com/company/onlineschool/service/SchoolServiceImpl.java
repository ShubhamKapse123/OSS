package com.company.onlineschool.service;

import com.company.onlineschool.dto.CourseRequest;
import com.company.onlineschool.dto.CourseResponse;
import com.company.onlineschool.dto.StudentRequest;
import com.company.onlineschool.entity.Course;
import com.company.onlineschool.entity.Student;
import com.company.onlineschool.exception.DuplicateEmailException;
import com.company.onlineschool.exception.ResourceNotFoundException;
import com.company.onlineschool.repository.CourseRepository;
import com.company.onlineschool.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SchoolServiceImpl implements SchoolService{
    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;

    public SchoolServiceImpl(CourseRepository courseRepository, StudentRepository studentRepository) {
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
    }

    @Transactional
    @Override
    public CourseResponse createCourse(CourseRequest request) {
        if(request==null){
            throw new IllegalArgumentException("invalid body");
        }
        Course course = new Course();
        CourseResponse courseResponse = null;
        course.setCourseName(request.getCourseName().trim());
        course.setCourseDescription(request.getCourseDescription().trim());
        course.setCredits(request.getCredits());
        Course courseSuccess = courseRepository.save(course);
        if(courseSuccess.getCourseId()!=null){
            courseResponse = new CourseResponse();
        courseResponse.setCourseId(courseSuccess.getCourseId());
        courseResponse.setCourseDescription(courseSuccess.getCourseDescription());
        courseResponse.setCourseName(courseSuccess.getCourseName());
        courseResponse.setCredits(courseSuccess.getCredits());
        courseResponse.setMassage("Course created successfully");
        }
        return courseResponse;
    }

    @Transactional
    @Override
    public Student createStudent(Long courseId, StudentRequest request) {
        if(request==null){
            throw new IllegalArgumentException("invalid body");
        }
        if(studentRepository.existsByEmailIgnoreCase(request.getEmail())) throw new DuplicateEmailException("Email already exists");
        Student student = new Student();
        Course course= courseRepository.findById(courseId).orElseThrow(()->new ResourceNotFoundException("course missing"));
        student.setFirstName(request.getFirstName());
        student.setLastName(request.getLastName());
        student.setEmail(request.getEmail());
        student.setCourse(course);
        return studentRepository.save(student);
    }


    @Override @Transactional
    public Student getStudent(Long studentId) {
        Optional<Student> student = studentRepository.findById(studentId);
        return student.orElseThrow(()->new ResourceNotFoundException("student missing"));
    }
}
