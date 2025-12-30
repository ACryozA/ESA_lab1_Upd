package com.example.demo.repository;

import com.example.demo.model.DanceLesson;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.List;

@Stateless
@NoArgsConstructor(access = AccessLevel.PUBLIC)
public class DanceLessonRepository {
    @PersistenceContext(unitName = "postgres")
    private EntityManager entityManager;

    public void save(DanceLesson lesson) {
        entityManager.persist(lesson);
    }

    public DanceLesson update(DanceLesson lesson) {
        return entityManager.merge(lesson);
    }

    public void delete(int id) {
        DanceLesson lesson = entityManager.find(DanceLesson.class, id);
        if (lesson != null) {
            entityManager.remove(lesson);
        }
    }

    public List<DanceLesson> findAll() {
        TypedQuery<DanceLesson> query = entityManager.createQuery(
                "SELECT dl FROM DanceLesson dl", DanceLesson.class);
        return query.getResultList();
    }

    public DanceLesson findById(int id) {
        return entityManager.find(DanceLesson.class, id);
    }
}
