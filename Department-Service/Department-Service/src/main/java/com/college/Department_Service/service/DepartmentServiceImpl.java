package com.college.departmentservice.service;

import com.college.departmentservice.dto.DepartmentDTO;
import com.college.departmentservice.model.Department;
import com.college.departmentservice.repository.DepartmentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository repository;

    public DepartmentServiceImpl(DepartmentRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<DepartmentDTO> getAllDepartments() {
        return repository.findAll().stream()
                .map(d -> new DepartmentDTO(d.getId(), d.getName(), d.getHead(), d.getBuilding()))
                .toList();
    }

    @Override
    public DepartmentDTO getDepartmentById(Long id) {
        Department d = repository.findById(id).orElseThrow();
        return new DepartmentDTO(d.getId(), d.getName(), d.getHead(), d.getBuilding());
    }

    @Override
    public DepartmentDTO createDepartment(DepartmentDTO dto) {
        Department d = new Department(null, dto.getName(), dto.getHead(), dto.getBuilding());
        Department saved = repository.save(d);
        return new DepartmentDTO(saved.getId(), saved.getName(), saved.getHead(), saved.getBuilding());
    }

    @Override
    public DepartmentDTO updateDepartment(Long id, DepartmentDTO dto) {
        Department d = repository.findById(id).orElseThrow();
        d.setName(dto.getName());
        d.setHead(dto.getHead());
        d.setBuilding(dto.getBuilding());
        repository.save(d);
        return dto;
    }

    @Override
    public void deleteDepartment(Long id) {
        repository.deleteById(id);
    }
}
