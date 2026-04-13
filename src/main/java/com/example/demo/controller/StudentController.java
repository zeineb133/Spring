package com.example.demo.controller;

import com.example.demo.model.Student;
import com.example.demo.model.Course;
import com.example.demo.repository.StudentRepository;
import com.example.demo.repository.CourseRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    // 🔹 GET ALL
    @GetMapping
    public List<Student> getAll() {
        return studentRepository.findAll();
    }

    // 🔹 CREATE
    @PostMapping
    public Student create(@RequestBody @Valid Student student) {
        return studentRepository.save(student);
    }

    // 🔹 GET BY ID
    @GetMapping("/{id}")
    public Student getById(@PathVariable Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    // 🔹 DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        studentRepository.deleteById(id);
    }

    // 🔹 UPDATE
    @PutMapping("/{id}")
    public Student update(@PathVariable Long id, @RequestBody Student student) {

        Student s = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        s.setName(student.getName());
        s.setEmail(student.getEmail());

        return studentRepository.save(s);
    }

    // 🔹 PAGINATION
    @GetMapping("/page")
    public Page<Student> getStudents(Pageable pageable) {
        return studentRepository.findAll(pageable);
    }

    // 🔹 SEARCH BY NAME
    @GetMapping("/search")
    public List<Student> search(@RequestParam String name) {
        return studentRepository.findByName(name);
    }

    // ⭐ BONUS : ADD COURSE TO STUDENT (ManyToMany)
    @PutMapping("/{studentId}/add-course/{courseId}")
    public Student addCourse(@PathVariable Long studentId,
                             @PathVariable Long courseId) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        student.getCourses().add(course);

        return studentRepository.save(student);
    }

}