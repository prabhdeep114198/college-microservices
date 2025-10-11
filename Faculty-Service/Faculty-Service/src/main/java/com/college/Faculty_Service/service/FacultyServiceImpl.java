package com.college.facultyservice.service;

import com.college.facultyservice.dto.FacultyDTO;
import com.college.facultyservice.model.Faculty;
import com.college.facultyservice.repository.FacultyRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FacultyServiceImpl implements FacultyService {

    private final FacultyRepository repository;

    public FacultyServiceImpl(FacultyRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<FacultyDTO> getAllFaculty() {
        return repository.findAll().stream()
                .map(f -> new FacultyDTO(f.getId(), f.getName(), f.getEmail(), f.getDepartment(), f.getDesignation()))
                .toList();
    }

    @Override
    public FacultyDTO getFacultyById(Long id) {
        Faculty f = repository.findById(id).orElseThrow();
        return new FacultyDTO(f.getId(), f.getName(), f.getEmail(), f.getDepartment(), f.getDesignation());
    }

    @Override
    public FacultyDTO createFaculty(FacultyDTO dto) {
        Faculty f = new Faculty(null, dto.getName(), dto.getEmail(), dto.getDepartment(), dto.getDesignation());
        Faculty saved = repository.save(f);
        return new FacultyDTO(saved.getId(), saved.getName(), saved.getEmail(), saved.getDepartment(), saved.getDesignation());
    }

    @Override
    public FacultyDTO updateFaculty(Long id, FacultyDTO dto) {
        Faculty f = repository.findById(id).orElseThrow();
        f.setName(dto.getName());
        f.setEmail(dto.getEmail());
        f.setDepartment(dto.getDepartment());
        f.setDesignation(dto.getDesignation());
        repository.save(f);
        return dto;
    }

    @Override
    public void deleteFaculty(Long id) {
        repository.deleteById(id);
    }
}
