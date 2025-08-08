package com.example.lms.service;
import com.example.lms.domain.Lesson;
import com.example.lms.dto.LessonDtos;
import com.example.lms.repository.LessonRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class LessonService {
    private final LessonRepository repo;
    public LessonService(LessonRepository repo){this.repo=repo;}
    @Transactional
    public Lesson create(Long courseId, LessonDtos.CreateLesson req){
        Lesson l = new Lesson();
        l.setCourseId(courseId); l.setTitle(req.title); l.setSortOrder(req.sortOrder);
        l.setContentUrl(req.contentUrl); l.setDurationSec(req.durationSec);
        return repo.save(l);
    }
    public List<Lesson> listByCourse(Long courseId){
        return repo.findByCourseIdOrderBySortOrderAsc(courseId);
    }
}
