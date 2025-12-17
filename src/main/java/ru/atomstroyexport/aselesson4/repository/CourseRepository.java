package ru.atomstroyexport.aselesson4.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.atomstroyexport.aselesson4.domain.Course;

import java.util.Optional;

public interface CourseRepository extends JpaRepository<Course, Long> {
    Optional<Course> findByCode(String code);
    boolean existsByCode(String code);
}