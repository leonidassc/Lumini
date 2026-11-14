package com.example.lumini.entities;

import com.example.lumini.domain.Lesson;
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

    public LessonEntity(String description){
        this.description = description;
    }
    public Lesson toDomain(){
        return new Lesson(id, description);
    }
    public static LessonEntity fromDomain(Lesson lesson){
        return new LessonEntity(lesson.getDescription());
    }

}
