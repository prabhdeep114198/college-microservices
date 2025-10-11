package com.college.enrollmentservice.service;

import com.college.enrollmentservice.dto.EnrollmentDTO;
import java.util.List;

public interface EnrollmentService {
    List<EnrollmentDTO> getAllEnrollments();
    EnrollmentDTO getEnrollmentById(Long id);
    EnrollmentDTO createEnrollment(EnrollmentDTO dto);
    EnrollmentDTO updateEnrollment(Long id, EnrollmentDTO dto);
    void deleteEnrollment(Long id);
}
