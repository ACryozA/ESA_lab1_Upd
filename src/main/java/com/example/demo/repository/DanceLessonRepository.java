package com.example.demo.repository;

import com.example.demo.models.DanceLesson;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Stateless
@RequiredArgsConstructor
public class DanceLessonRepository {
       @PersistenceContext
    private EntityManager em;

    public List<DanceLesson> getAll() {
        return em.createQuery(
                        "SELECT n FROM DanceLesson n",
                        DanceLesson.class)
                .getResultList();
    }

    public void  save(DanceLesson newLesson){
        em.persist(newLesson);
        em.flush();
    }
}
