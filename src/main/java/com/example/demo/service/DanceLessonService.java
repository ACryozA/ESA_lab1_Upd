package com.example.demo.service;

import com.example.demo.model.DanceLesson;
import com.example.demo.model.DanceTeacher;
import com.example.demo.repository.DanceLessonRepository;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;

import java.util.List;

@Stateless
public class DanceLessonService {
    @EJB
    private DanceLessonRepository lessonRepository;

    public List<DanceLesson> getAll() {
        return lessonRepository.findAll();
    }

    public void save(DanceLesson newLesson) {
        lessonRepository.save(newLesson);
    }

    public DanceLesson getById(int id) {
        return lessonRepository.findById(id);
    }

    public void delete(int id) {
        lessonRepository.delete(id);
    }

    public void update(DanceLesson danceLesson) {
        lessonRepository.update(danceLesson);
    }
}
