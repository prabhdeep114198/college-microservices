package com.college.departmentservice.controller;

import com.college.departmentservice.dto.DepartmentDTO;
import com.college.departmentservice.service.DepartmentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService service;

    public DepartmentController(DepartmentService service) {
        this.service = service;
    }

    @GetMapping("/")
    public List<DepartmentDTO> getAll() {
        return service.getAllDepartments();
    }

    @GetMapping("/{id}")
    public DepartmentDTO getOne(@PathVariable Long id) {
        return service.getDepartmentById(id);
    }

    @PostMapping("/")
    public DepartmentDTO create(@RequestBody DepartmentDTO dto) {
        return service.createDepartment(dto);
    }

    @PutMapping("/{id}")
    public DepartmentDTO update(@PathVariable Long id, @RequestBody DepartmentDTO dto) {
        return service.updateDepartment(id, dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteDepartment(id);
        return "Deleted department with ID: " + id;
    }
}
