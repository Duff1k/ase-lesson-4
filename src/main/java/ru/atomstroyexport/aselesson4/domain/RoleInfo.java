package ru.atomstroyexport.aselesson4.domain;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "role_info")
public class RoleInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String code;

    @Column(nullable = false, length = 255)
    private String name;
}