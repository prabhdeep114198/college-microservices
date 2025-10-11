package com.college.facultyservice.controller;

import com.college.facultyservice.dto.FacultyDTO;
import com.college.facultyservice.service.FacultyService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/faculty")
public class FacultyController {

    private final FacultyService service;

    public FacultyController(FacultyService service) {
        this.service = service;
    }

    @GetMapping("/")
    public List<FacultyDTO> getAll() {
        return service.getAllFaculty();
    }

    @GetMapping("/{id}")
    public FacultyDTO getOne(@PathVariable Long id) {
        return service.getFacultyById(id);
    }

    @PostMapping("/")
    public FacultyDTO create(@RequestBody FacultyDTO dto) {
        return service.createFaculty(dto);
    }

    @PutMapping("/{id}")
    public FacultyDTO update(@PathVariable Long id, @RequestBody FacultyDTO dto) {
        return service.updateFaculty(id, dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteFaculty(id);
        return "Deleted faculty with ID: " + id;
    }
}
