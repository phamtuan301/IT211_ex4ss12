package com.example.ex4ss12.service;
import com.example.ex4ss12.exception.StudentNotFoundException;
import com.example.ex4ss12.model.Student;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class StudentService {

    private final List<Student> students =
            new ArrayList<>();

    private Long currentId = 1L;

    public StudentService() {

        students.add(
                new Student(
                        currentId++,
                        "SV001",
                        "Nguyen Van A",
                        "CNTT",
                        3.5
                )
        );

        students.add(
                new Student(
                        currentId++,
                        "SV002",
                        "Tran Van B",
                        "KTPM",
                        3.8
                )
        );
    }

    // GET ALL
    public List<Student> getAllStudents() {
        return students;
    }

    // GET BY ID
    public Student getStudentById(Long id) {

        return students.stream()
                .filter(student ->
                        student.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> {

                    log.warn(
                            "Student not found with id: {}",
                            id
                    );

                    return new StudentNotFoundException(
                            "Student not found with id: " + id
                    );
                });
    }

    // CREATE
    public Student addStudent(Student student) {

        student.setId(currentId++);

        students.add(student);

        return student;
    }

    // UPDATE
    public Student updateStudent(
            Long id,
            Student updatedStudent
    ) {

        Student existingStudent =
                getStudentById(id);

        existingStudent.setStudentCode(
                updatedStudent.getStudentCode()
        );

        existingStudent.setFullName(
                updatedStudent.getFullName()
        );

        existingStudent.setMajor(
                updatedStudent.getMajor()
        );

        existingStudent.setGpa(
                updatedStudent.getGpa()
        );

        return existingStudent;
    }

    // DELETE
    public void deleteStudent(Long id) {

        Student student =
                getStudentById(id);

        students.remove(student);
    }
}
