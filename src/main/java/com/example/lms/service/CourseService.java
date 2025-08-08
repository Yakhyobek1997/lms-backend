package com.example.lms.service;
import com.example.lms.domain.Course;
import com.example.lms.dto.CourseDtos;
import com.example.lms.repository.CourseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CourseService {
    private final CourseRepository repo;
    public CourseService(CourseRepository repo){this.repo=repo;}
    @Transactional
    public Course create(Long instructorId, CourseDtos.CreateCourse req){
        Course c = new Course();
        c.setTitle(req.title); c.setSlug(req.slug); c.setDescription(req.description);
        c.setPrice(req.price); c.setLevel(req.level); c.setCategory(req.category);
        c.setInstructorId(instructorId);
        return repo.save(c);
    }
    public Page<Course> list(String search, int page, int size){
        // Simple paging; for demo use repo.findAll
        return repo.findAll(PageRequest.of(page, size));
    }
    public Course getBySlug(String slug){ return repo.findBySlug(slug).orElseThrow(); }
}
