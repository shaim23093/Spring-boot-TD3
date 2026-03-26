package com.example.TD3_spring_boot.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class Students {
    private String reference;
    private String firstName;
    private String lastName;
    private int age;
}
