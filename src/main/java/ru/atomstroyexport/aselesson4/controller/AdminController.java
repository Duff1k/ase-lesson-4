package ru.atomstroyexport.aselesson4.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.atomstroyexport.aselesson4.controller.dto.CourseDto;
import ru.atomstroyexport.aselesson4.controller.dto.CreateCourseRequest;
import ru.atomstroyexport.aselesson4.service.CourseService;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final CourseService courseService;

    @PostMapping("/courses")
    @PreAuthorize("hasRole('ADMIN')")
    public CourseDto createCourse(@Valid @RequestBody CreateCourseRequest req) {
        return courseService.createCourse(req);
    }
}
