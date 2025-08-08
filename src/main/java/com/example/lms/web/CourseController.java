package com.example.lms.web;
import com.example.lms.domain.Course;
import com.example.lms.dto.CourseDtos;
import com.example.lms.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseService service;
    public CourseController(CourseService service){this.service=service;}

    // NOTE: For demo, instructorId is taken from header; in production use JWT claims.
    @PostMapping
    public ResponseEntity<Course> create(@RequestHeader("X-USER-ID") Long instructorId,
                                         @Valid @RequestBody CourseDtos.CreateCourse req){
        return ResponseEntity.ok(service.create(instructorId, req));
    }
    @GetMapping
    public ResponseEntity<Page<Course>> list(@RequestParam(defaultValue="") String search,
                                             @RequestParam(defaultValue="0") int page,
                                             @RequestParam(defaultValue="10") int size){
        return ResponseEntity.ok(service.list(search, page, size));
    }
    @GetMapping("/{slug}")
    public ResponseEntity<Course> get(@PathVariable String slug){
        return ResponseEntity.ok(service.getBySlug(slug));
    }
}
