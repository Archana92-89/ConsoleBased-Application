package com.spring.orm.dao;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.orm.hibernate5.HibernateTemplate;

import com.spring.orm.entities.Student;

public class StudentDao {

    private HibernateTemplate hibernateTemplate;

    // insert
    @Transactional
    public int insert(Student student) {
        Integer i = (Integer) this.hibernateTemplate.save(student);
        return i;
    }


    // update
    @Transactional
    public void update(Student student) {
        this.hibernateTemplate.update(student);
    }

    // delete
    @Transactional
    public void delete(int id) {
        Student student = this.hibernateTemplate.get(Student.class, id);
        this.hibernateTemplate.delete(student);
    }

    // get single
    public Student getStudent(int id) {
        return this.hibernateTemplate.get(Student.class, id);
    }

    // get all
    public List<Student> getAllStudents() {
        return this.hibernateTemplate.loadAll(Student.class);
    }

    public HibernateTemplate getHibernateTemplate() {
        return hibernateTemplate;
    }

    public void setHibernateTemplate(HibernateTemplate hibernateTemplate) {
        this.hibernateTemplate = hibernateTemplate;
    }
}
