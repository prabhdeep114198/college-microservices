package com.college.departmentservice.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentDTO {
    private Long id;
    private String name;
    private String head;
    private String building;
}
