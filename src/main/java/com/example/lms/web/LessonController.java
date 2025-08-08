package com.example.lms.web;
import com.example.lms.domain.Lesson;
import com.example.lms.dto.LessonDtos;
import com.example.lms.service.LessonService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/courses/{courseId}/lessons")
public class LessonController {
    private final LessonService service;
    public LessonController(LessonService service){this.service=service;}
    @PostMapping
    public ResponseEntity<Lesson> create(@PathVariable Long courseId,
                                         @Valid @RequestBody LessonDtos.CreateLesson req){
        return ResponseEntity.ok(service.create(courseId, req));
    }
    @GetMapping
    public ResponseEntity<List<Lesson>> list(@PathVariable Long courseId){
        return ResponseEntity.ok(service.listByCourse(courseId));
    }
}
