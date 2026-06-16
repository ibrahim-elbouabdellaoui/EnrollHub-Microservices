package com.ibrahim.enrollment.student_service.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ibrahim.enrollment.student_service.entities.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {

    Optional<Student> findByEmail(String email) ;

    Optional<Student> findByCnie(String cnie) ;
    
}
