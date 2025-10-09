package com.example.demo.service;

import com.example.demo.models.DanceLesson;
import com.example.demo.models.DanceTeacher;
import com.example.demo.repository.DanceLessonRepository;
import com.example.demo.repository.DanceTeacherRepository;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import java.util.List;

@Stateless
public class DanceTeacherService {
    @EJB
    private DanceTeacherRepository teacherRepository;

    public List<DanceTeacher> getAll() {
        return teacherRepository.getAll();
    }
    public void save(DanceTeacher newTeacher) {
        teacherRepository.save(newTeacher);
    }
}
