package com.college.enrollmentservice.controller;

import com.college.enrollmentservice.dto.EnrollmentDTO;
import com.college.enrollmentservice.service.EnrollmentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    private final EnrollmentService service;

    public EnrollmentController(EnrollmentService service) {
        this.service = service;
    }

    @GetMapping("/")
    public List<EnrollmentDTO> getAll() {
        return service.getAllEnrollments();
    }

    @GetMapping("/{id}")
    public EnrollmentDTO getOne(@PathVariable Long id) {
        return service.getEnrollmentById(id);
    }

    @PostMapping("/")
    public EnrollmentDTO create(@RequestBody EnrollmentDTO dto) {
        return service.createEnrollment(dto);
    }

    @PutMapping("/{id}")
    public EnrollmentDTO update(@PathVariable Long id, @RequestBody EnrollmentDTO dto) {
        return service.updateEnrollment(id, dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteEnrollment(id);
        return "Deleted enrollment with ID: " + id;
    }
}
