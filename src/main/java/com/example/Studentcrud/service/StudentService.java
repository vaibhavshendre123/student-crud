package com.example.Studentcrud.service;

import com.example.Studentcrud.model.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;  // ✅ Correct import
import java.util.List;

public interface StudentService {
    Student createStudent(Student student);
    List<Student> getAllStudents();
    Student getStudentById(Long id);
    Student updateStudent(Long id, Student student);
    void deleteStudent(Long id);

    // NEW
    Page<Student> getStudentsPaginated(Pageable pageable);
}