package com.example.demo.repository;

import com.example.demo.models.DanceLesson;
import com.example.demo.models.DanceTeacher;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Stateless
@RequiredArgsConstructor
public class DanceTeacherRepository {
     @PersistenceContext
    private EntityManager em;
    public List<DanceTeacher> getAll() {
        return em.createQuery(
                        "SELECT n FROM DanceTeacher n",
                        DanceTeacher.class)
                .getResultList();
    }

    public void  save(DanceTeacher newTeacher){
        em.persist(newTeacher);
        em.flush();
    }
}
