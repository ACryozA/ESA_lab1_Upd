package com.example.demo.repository;

import com.example.demo.model.DanceTeacher;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.List;

@Stateless
@NoArgsConstructor(access = AccessLevel.PUBLIC)
public class DanceTeacherRepository {
    @PersistenceContext(unitName = "postgres")
    private EntityManager entityManager;

    public void save(DanceTeacher lesson) {
        entityManager.persist(lesson);
    }

    public DanceTeacher update(DanceTeacher lesson) {
        return entityManager.merge(lesson);
    }

    public void delete(int id) {
        DanceTeacher lesson = entityManager.find(DanceTeacher.class, id);
        if (lesson != null) {
            entityManager.remove(lesson);
        }
    }

    public List<DanceTeacher> findAll() {
        TypedQuery<DanceTeacher> query = entityManager.createQuery(
                "SELECT dt FROM DanceTeacher dt", DanceTeacher.class);
        return query.getResultList();
    }

    public DanceTeacher findById(int id) {
        return entityManager.find(DanceTeacher.class, id);
    }
}
