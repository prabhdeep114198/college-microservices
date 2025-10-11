package com.college.courseservice.service;

import com.college.courseservice.dto.CourseDTO;
import com.college.courseservice.model.Course;
import com.college.courseservice.repository.CourseRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository repository;

    public CourseServiceImpl(CourseRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<CourseDTO> getAllCourses() {
        return repository.findAll().stream()
                .map(c -> new CourseDTO(c.getId(), c.getCode(), c.getName(), c.getCredits(), c.getDepartment()))
                .toList();
    }

    @Override
    public CourseDTO getCourseById(Long id) {
        Course c = repository.findById(id).orElseThrow();
        return new CourseDTO(c.getId(), c.getCode(), c.getName(), c.getCredits(), c.getDepartment());
    }

    @Override
    public CourseDTO createCourse(CourseDTO dto) {
        Course c = new Course(null, dto.getCode(), dto.getName(), dto.getCredits(), dto.getDepartment());
        Course saved = repository.save(c);
        return new CourseDTO(saved.getId(), saved.getCode(), saved.getName(), saved.getCredits(), saved.getDepartment());
    }

    @Override
    public CourseDTO updateCourse(Long id, CourseDTO dto) {
        Course c = repository.findById(id).orElseThrow();
        c.setCode(dto.getCode());
        c.setName(dto.getName());
        c.setCredits(dto.getCredits());
        c.setDepartment(dto.getDepartment());
        repository.save(c);
        return dto;
    }

    @Override
    public void deleteCourse(Long id) {
        repository.deleteById(id);
    }
}
