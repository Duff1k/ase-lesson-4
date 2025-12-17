package ru.atomstroyexport.aselesson4.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseDto {
    private Long id;
    private String code;
    private String title;
    private String description;
    private boolean active;
}
