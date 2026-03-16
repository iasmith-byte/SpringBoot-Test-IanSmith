package com.webdev.models.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="states")
@Data
public class States {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length=2, nullable=false)
    private String code;

    @Column(length=50, nullable=false)
    private String state;

}
