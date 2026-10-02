package com.example.lumini.gateways;

import com.example.lumini.domain.Lesson;
import org.springframework.stereotype.Component;

@Component
public class LessonGatewayImpl implements LessonGateway {

     @Override
     public Lesson getAll(){
         final Lesson lesson = new Lesson(1l,"Lição soma");
         return lesson;
     }

}
