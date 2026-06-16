package com.ibrahim.enrollment.course_service.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ibrahim.enrollment.course_service.entities.Course;

@Repository
public interface  CourseRepository extends JpaRepository<Course,Long> {



    
    
}
