package com.example.TD3_spring_boot.validator;


import com.example.TD3_spring_boot.entity.Students;
import com.example.TD3_spring_boot.exception.BadRequestException;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StudentsValidator {
    public void validate(List<Students> students) {

        if (students == null || students.isEmpty()) {
            throw new BadRequestException("La liste des étudiants est vide");
        }

        for (Students s : students) {

            if (s.getReference() == null || s.getReference().isEmpty()) {
                throw new BadRequestException("Reference manquante");
            }

            if (s.getFirstName() == null || s.getFirstName().isEmpty()) {
                throw new BadRequestException("FirstName manquant");
            }

            if (s.getLastName() == null || s.getLastName().isEmpty()) {
                throw new BadRequestException("LastName manquant");
            }

            if (s.getAge() <= 0) {
                throw new BadRequestException("Age invalide");
            }
        }
    }
}
