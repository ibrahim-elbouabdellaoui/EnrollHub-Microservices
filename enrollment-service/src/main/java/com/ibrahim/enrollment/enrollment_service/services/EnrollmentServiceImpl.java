package com.ibrahim.enrollment.enrollment_service.services;


import com.ibrahim.enrollment.enrollment_service.clients.CourseClient;
import com.ibrahim.enrollment.enrollment_service.clients.StudentClient;
import com.ibrahim.enrollment.enrollment_service.dtos.CourseDto;
import com.ibrahim.enrollment.enrollment_service.dtos.EnrollmentRequestDto;
import com.ibrahim.enrollment.enrollment_service.dtos.EnrollmentResponseDto;
import com.ibrahim.enrollment.enrollment_service.dtos.StudentDto;
import com.ibrahim.enrollment.enrollment_service.entities.Enrollment;
import com.ibrahim.enrollment.enrollment_service.repositories.EnrollmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentClient studentClient;
    private final CourseClient courseClient;

    @Override
    public EnrollmentResponseDto enroll(
            EnrollmentRequestDto dto) {

        // Vérifier que l'étudiant existe
        StudentDto student =
                studentClient.getStudentByCnie(dto.getCnie());

        if (student == null) {
            throw new RuntimeException(
                    "Student not found");
        }

        // Vérifier que le cours existe
        CourseDto course =
                courseClient.getCourseById(dto.getCourseId());

        if (course == null) {
            throw new RuntimeException(
                    "Course not found");
        }

        // Maximum 3 étudiants par cours
        long totalEnrollments =
                enrollmentRepository.countByCourseId(
                        dto.getCourseId());

        if (totalEnrollments >= 3) {
            throw new RuntimeException(
                    "Course is already full");
        }

        Enrollment enrollment =
                Enrollment.builder()
                        .studentId(student.getId())
                        .courseId(course.getId())
                        .enrollmentDate(LocalDateTime.now())
                        .build();

        Enrollment saved =
                enrollmentRepository.save(enrollment);

        return EnrollmentResponseDto.builder()
                .enrollmentId(saved.getId())
                .studentCnie(student.getCnie())
                .courseName(course.getTitle())
                .date(saved.getEnrollmentDate().toString())
                .deletable(true)
                .build();
    }

    @Override
    public List<EnrollmentResponseDto> getStudentDashboard(
            String cnie) {

        StudentDto student =
                studentClient.getStudentByCnie(cnie);

        if (student == null) {
            throw new RuntimeException(
                    "Student not found");
        }

        List<Enrollment> enrollments =
                enrollmentRepository.findByStudentId(
                        student.getId());

        return enrollments.stream()
                .map(enrollment -> {

                    CourseDto course =
                            courseClient.getCourseById(
                                    enrollment.getCourseId());

                    boolean deletable =
                            Duration.between(
                                    enrollment.getEnrollmentDate(),
                                    LocalDateTime.now()
                            ).toHours() < 24;

                    return EnrollmentResponseDto.builder()
                            .enrollmentId(
                                    enrollment.getId())
                            .studentCnie(
                                    student.getCnie())
                            .courseName(
                                    course.getTitle())
                            .credits(course.getCredits())
                            .description(course.getDescription())
                            .date(
                                    enrollment
                                            .getEnrollmentDate()
                                            .toString())
                            .deletable(
                                    deletable)
                            .build();
                })
                .toList();
    }

    @Override
    public void cancelEnrollment(
            Long enrollmentId) {

        Enrollment enrollment =
                enrollmentRepository.findById(
                                enrollmentId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Enrollment not found"));

        boolean deletable =
                Duration.between(
                        enrollment.getEnrollmentDate(),
                        LocalDateTime.now()
                ).toHours() < 24;

        if (!deletable) {
            throw new RuntimeException(
                    "Cancellation period expired (24h)");
        }

        enrollmentRepository.delete(enrollment);
    }



    @Override
    public Long getEnrolledCount(Long id){

        return enrollmentRepository.countByCourseId(id) ;


    }
}
