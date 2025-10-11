package com.college.courseservice.controller;

import com.college.courseservice.dto.CourseDTO;
import com.college.courseservice.service.CourseService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    @GetMapping("/")
    public List<CourseDTO> getAll() {
        return service.getAllCourses();
    }

    @GetMapping("/{id}")
    public CourseDTO getOne(@PathVariable Long id) {
        return service.getCourseById(id);
    }

    @PostMapping("/")
    public CourseDTO create(@RequestBody CourseDTO dto) {
        return service.createCourse(dto);
    }

    @PutMapping("/{id}")
    public CourseDTO update(@PathVariable Long id, @RequestBody CourseDTO dto) {
        return service.updateCourse(id, dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteCourse(id);
        return "Deleted course with ID: " + id;
    }
}
