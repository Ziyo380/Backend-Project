package com.example.demo.web.rest;

import com.example.demo.model.Student1;
import com.example.demo.repository.StudentRepository; // Fixed: StudentRepository
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentResource {

    private final StudentRepository studentRepository; // Fixed: StudentRepository

    public StudentResource(StudentRepository studentRepository) { // Fixed: StudentRepository
        this.studentRepository = studentRepository;
    }

    // GET all students
    @GetMapping
    public List<Student1> getAllStudents() {
        return studentRepository.findAll(); // Fixed: studentRepository
    }

    // GET student by ID
    @GetMapping("/{id}")
    public ResponseEntity<Student1> getStudentById(@PathVariable Long id) {
        return studentRepository.findById(id) // Fixed: studentRepository
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST create student
    @PostMapping
    public Student1 createStudent(@RequestBody Student1 student1) {
        return studentRepository.save(student1); // Fixed: studentRepository
    }

    // PUT update student
    @PutMapping("/{id}")
    public ResponseEntity<Student1> updateStudent(@PathVariable Long id, @RequestBody Student1 student1) {
        return studentRepository.findById(id) // Fixed: studentRepository
                .map(existing -> {
                    existing.setName(student1.getName());
                    existing.setLastname(student1.getLastname());
                    existing.setAge(student1.getAge());
                    studentRepository.save(existing); // Fixed: studentRepository
                    return ResponseEntity.ok(existing);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE student
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        if (studentRepository.existsById(id)) { // Fixed: studentRepository
            studentRepository.deleteById(id); // Fixed: studentRepository
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}