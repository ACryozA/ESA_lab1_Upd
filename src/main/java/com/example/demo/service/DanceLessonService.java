package com.example.demo.service;

import com.example.demo.models.DanceLesson;
import com.example.demo.repository.DanceLessonRepository;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;

import java.util.List;

@Stateless
public class DanceLessonService {
     @EJB
    private DanceLessonRepository lessonRepository;
    public List<DanceLesson> getAll() {
        return lessonRepository.getAll();
    }
    public void save(DanceLesson newLesson) {
        lessonRepository.save(newLesson);
    }
}
