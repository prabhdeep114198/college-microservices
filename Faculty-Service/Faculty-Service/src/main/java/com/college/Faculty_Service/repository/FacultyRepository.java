package com.college.facultyservice.repository;

import com.college.facultyservice.model.Faculty;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FacultyRepository extends JpaRepository<Faculty, Long> { }
