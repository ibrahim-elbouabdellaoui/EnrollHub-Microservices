package com.ibrahim.enrollment.enrollment_service.repositories;


import com.ibrahim.enrollment.enrollment_service.entities.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnrollmentRepository
        extends JpaRepository<Enrollment, Long> {

    long countByCourseId(Long courseId);

    List<Enrollment> findByStudentId(Long studentId);

}
