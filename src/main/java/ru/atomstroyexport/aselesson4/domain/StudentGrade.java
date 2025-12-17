package ru.atomstroyexport.aselesson4.domain;

import jakarta.persistence.*;
import lombok.Data;
import ru.atomstroyexport.aselesson4.domain.enums.GradeType;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Data
@Entity
@Table(name = "student_grades")
public class StudentGrade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "enrollment_id", nullable = false)
    private Enrollment enrollment;

    @Column(name = "grade_value", nullable = false, precision = 5, scale = 2)
    private BigDecimal gradeValue;

    @Enumerated(EnumType.STRING)
    @Column(name = "grade_type", nullable = false, length = 30)
    private GradeType gradeType;

    @Column(length = 1000)
    private String comment;

    @Column(name = "graded_at", nullable = false)
    private OffsetDateTime gradedAt;
}
