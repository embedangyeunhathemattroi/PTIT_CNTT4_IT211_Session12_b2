package com.example.javawebservice_ss12_b2.model;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Course {
    private Long id;
    private String courseName;
    private String instructor;
    private Integer durationHours;
    private Double fee;
}