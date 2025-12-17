package ru.atomstroyexport.aselesson4.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.atomstroyexport.aselesson4.controller.dto.CourseDto;
import ru.atomstroyexport.aselesson4.controller.dto.CreateCourseRequest;
import ru.atomstroyexport.aselesson4.domain.Course;
import ru.atomstroyexport.aselesson4.repository.CourseRepository;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;

    @Transactional
    public CourseDto createCourse(CreateCourseRequest req) {
        String normalizedCode = req.getCode();

        if (courseRepository.existsByCode(normalizedCode)) {
            throw new IllegalArgumentException("Course with code '" + normalizedCode + "' already exists");
        }

        Course course = new Course();
        course.setCode(normalizedCode);
        course.setTitle(req.getTitle().trim());
        course.setDescription(req.getDescription());
        course.setActive(req.getActive());

        Course saved = courseRepository.save(course);

        return new CourseDto(
                saved.getId(),
                saved.getCode(),
                saved.getTitle(),
                saved.getDescription(),
                saved.isActive()
        );
    }
}