package com.college.facultyservice.service;

import com.college.facultyservice.dto.FacultyDTO;
import java.util.List;

public interface FacultyService {
    List<FacultyDTO> getAllFaculty();
    FacultyDTO getFacultyById(Long id);
    FacultyDTO createFaculty(FacultyDTO dto);
    FacultyDTO updateFaculty(Long id, FacultyDTO dto);
    void deleteFaculty(Long id);
}
