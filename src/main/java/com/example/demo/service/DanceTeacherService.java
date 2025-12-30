package com.example.demo.service;

import com.example.demo.model.DanceTeacher;
import com.example.demo.repository.DanceTeacherRepository;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;

import java.util.List;

@Stateless
public class DanceTeacherService {
    @EJB
    private DanceTeacherRepository teacherRepository;

    public List<DanceTeacher> getAll() {
        return teacherRepository.findAll();
    }

    public void save(DanceTeacher newTeacher) {
        teacherRepository.save(newTeacher);
    }

    public DanceTeacher getById(int id) {
        return teacherRepository.findById(id);
    }

    public void delete(int id) {
        teacherRepository.delete(id);
    }

    public void update(DanceTeacher danceTeacher) {
        teacherRepository.update(danceTeacher);
    }
}
