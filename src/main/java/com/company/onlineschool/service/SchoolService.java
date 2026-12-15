package com.company.onlineschool.service;

import com.company.onlineschool.dto.CourseRequest;
import com.company.onlineschool.dto.CourseResponse;
import com.company.onlineschool.dto.StudentRequest;
import com.company.onlineschool.entity.Course;
import com.company.onlineschool.entity.Student;
import com.company.onlineschool.repository.StudentRepository;

public interface SchoolService {
   CourseResponse createCourse(CourseRequest request);
   Student createStudent(Long courseId, StudentRequest request);
   Student getStudent(Long studentId);
}
