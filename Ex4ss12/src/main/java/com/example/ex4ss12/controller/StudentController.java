package com.example.ex4ss12.controller;
import com.example.ex4ss12.model.Student;
import com.example.ex4ss12.service.StudentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
@Slf4j
public class StudentController {

    private final StudentService studentService;

    // GET ALL
    @GetMapping
    public ResponseEntity<List<Student>>
    getAllStudents() {

        log.info(
                "GET request received: /api/students"
        );

        return ResponseEntity.ok(
                studentService.getAllStudents()
        );
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Student>
    getStudentById(
            @PathVariable Long id
    ) {

        log.info(
                "GET request received: /api/students/{}",
                id
        );

        return ResponseEntity.ok(
                studentService.getStudentById(id)
        );
    }

    // CREATE
    @PostMapping
    public ResponseEntity<Student>
    addStudent(
            @RequestBody Student student
    ) {

        log.info(
                "POST request received: /api/students"
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        studentService.addStudent(student)
                );
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Student>
    updateStudent(
            @PathVariable Long id,
            @RequestBody Student student
    ) {

        log.info(
                "PUT request received: /api/students/{}",
                id
        );

        return ResponseEntity.ok(
                studentService.updateStudent(
                        id,
                        student
                )
        );
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>
    deleteStudent(
            @PathVariable Long id
    ) {

        log.info(
                "DELETE request received: /api/students/{}",
                id
        );

        studentService.deleteStudent(id);

        return ResponseEntity.noContent().build();
    }
}