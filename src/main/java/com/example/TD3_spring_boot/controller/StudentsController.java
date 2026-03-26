package com.example.TD3_spring_boot.controller;

import com.example.TD3_spring_boot.entity.Students;
import com.example.TD3_spring_boot.exception.BadRequestException;
import com.example.TD3_spring_boot.service.StudentService;
import com.example.TD3_spring_boot.validator.StudentsValidator;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
public class StudentsController {
    private final StudentService studentService;
    private final StudentsValidator studentsValidator;

    public StudentsController(StudentService studentService,
                              StudentsValidator studentsValidator) {
        this.studentService = studentService;
        this.studentsValidator = studentsValidator;
    }

    @PostMapping("/students")
    public ResponseEntity<?> addStudents(@RequestBody List<Students> students) {

        try {
            studentsValidator.validate(students);

            List<Students> result = studentService.addStudents(students);

            return ResponseEntity.status(HttpStatus.CREATED).body(result);

        } catch (BadRequestException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur serveur");
        }
    }

    @GetMapping("/students")
    public ResponseEntity<?> getStudents(
            @RequestHeader(value = "Accept", required = false) String accept) {

        try {
            if (accept == null) {
                throw new BadRequestException("Header Accept manquant");
            }

            List<Students> students = studentService.getAllStudents();

            if (accept.equals("application/json")) {
                return ResponseEntity.ok(students);
            }

            if (accept.equals("text/plain")) {
                String result = students.stream()
                        .map(s -> s.getFirstName() + " " + s.getLastName())
                        .collect(Collectors.joining(", "));
                return ResponseEntity.ok(result);
            }

            return ResponseEntity
                    .status(HttpStatus.NOT_IMPLEMENTED)
                    .body("Format non supporté");

        } catch (BadRequestException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }
}
