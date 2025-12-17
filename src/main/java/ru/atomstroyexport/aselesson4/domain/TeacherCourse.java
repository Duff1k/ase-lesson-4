package ru.atomstroyexport.aselesson4.domain;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(
        name = "teacher_courses",
        uniqueConstraints = @UniqueConstraint(
                name = "uq_teacher_courses_teacher_courses",
                columnNames = {"teacher_id", "course_id"}
        )
)
public class TeacherCourse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "teacher_id", nullable = false)
    private Teacher teacher;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

}
