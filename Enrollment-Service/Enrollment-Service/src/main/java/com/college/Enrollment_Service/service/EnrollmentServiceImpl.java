package com.college.enrollmentservice.service;

import com.college.enrollmentservice.dto.EnrollmentDTO;
import com.college.enrollmentservice.model.Enrollment;
import com.college.enrollmentservice.repository.EnrollmentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository repository;

    public EnrollmentServiceImpl(EnrollmentRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<EnrollmentDTO> getAllEnrollments() {
        return repository.findAll().stream()
                .map(e -> new EnrollmentDTO(e.getId(), e.getStudentId(), e.getCourseId(), e.getSemester(), e.getGrade()))
                .toList();
    }

    @Override
    public EnrollmentDTO getEnrollmentById(Long id) {
        Enrollment e = repository.findById(id).orElseThrow();
        return new EnrollmentDTO(e.getId(), e.getStudentId(), e.getCourseId(), e.getSemester(), e.getGrade());
    }

    @Override
    public EnrollmentDTO createEnrollment(EnrollmentDTO dto) {
        Enrollment e = new Enrollment(null, dto.getStudentId(), dto.getCourseId(), dto.getSemester(), dto.getGrade());
        Enrollment saved = repository.save(e);
        return new EnrollmentDTO(saved.getId(), saved.getStudentId(), saved.getCourseId(), saved.getSemester(), saved.getGrade());
    }

    @Override
    public EnrollmentDTO updateEnrollment(Long id, EnrollmentDTO dto) {
        Enrollment e = repository.findById(id).orElseThrow();
        e.setStudentId(dto.getStudentId());
        e.setCourseId(dto.getCourseId());
        e.setSemester(dto.getSemester());
        e.setGrade(dto.getGrade());
        repository.save(e);
        return dto;
    }

    @Override
    public void deleteEnrollment(Long id) {
        repository.deleteById(id);
    }
}
