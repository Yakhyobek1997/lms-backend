package com.example.lms.repository;
import com.example.lms.domain.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    Optional<Enrollment> findByUserIdAndCourseId(Long userId, Long courseId);
}
