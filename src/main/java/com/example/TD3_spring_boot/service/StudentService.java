package com.example.TD3_spring_boot.service;

import com.example.TD3_spring_boot.entity.Students;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    private final List<Students> students = new ArrayList<>();

    public List<Students> addStudents(List<Students> newStudents) {
        students.addAll(newStudents);
        return students;
    }

    public List<Students> getAllStudents() {
        return students;
    }
}
