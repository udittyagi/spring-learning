package com.udit.jdbcDemo.dao;

import com.udit.jdbcDemo.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class StudentDAOImpl implements  StudentDAO{
    private EntityManager entityManager;

    @Autowired
    public StudentDAOImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }
    @Override
    @Transactional
    public void save(Student student) {
        entityManager.persist(student);
    }

    @Override
    public Student findById(Integer id) {
        return entityManager.find(Student.class, id);
    }

    @Override
    public List<Student> findAll() {
        // Create a query
        TypedQuery<Student> query = entityManager.createQuery("FROM Student order by firstName asc", Student.class);
        // Fetch all students
        return query.getResultList();
    }

    @Override
    public List<Student> findByFirstName(String theFirstName) {
        TypedQuery<Student> query = entityManager.createQuery("FROM Student WHERE firstName=:qFirstName", Student.class);
        query.setParameter("qFirstName", theFirstName);
        return query.getResultList();
    }

    @Override
    @Transactional
    public void update(Student student) {
        entityManager.merge(student);
    }

    @Override
    @Transactional
    public void delete(Integer id){
        Student student = this.findById(id);
        entityManager.remove(student);
    }

    @Override
    @Transactional
    public int deleteAll() {
        int numOfRowsDeleted = entityManager.createQuery("DELETE FROM Student").executeUpdate();
        return numOfRowsDeleted;
    }
}
