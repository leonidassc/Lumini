package com.example.lumini.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "lesson")
public class LessonEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String description;

    protected LessonEntity(){

    }
    public LessonEntity(Long id, String description){
        this.id = id;
        this.description = description;
    }
}
