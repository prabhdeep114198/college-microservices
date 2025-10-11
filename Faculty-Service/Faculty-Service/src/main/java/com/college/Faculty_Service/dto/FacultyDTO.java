package com.college.facultyservice.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FacultyDTO {
    private Long id;
    private String name;
    private String email;
    private String department;
    private String designation;
}
