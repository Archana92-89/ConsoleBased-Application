package com.spring.orm;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.spring.orm.dao.StudentDao;
import com.spring.orm.entities.Student;

public class App {

    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("config.xml");

        StudentDao studentDao = context.getBean("studentDao", StudentDao.class);

        // insert
        Student student = new Student(101, "Archana", "Aligarh");
        studentDao.insert(student);

        // get single
        Student s = studentDao.getStudent(101);
        System.out.println(s);

        // update
        s.setCity("Delhi");
        studentDao.update(s);

        // get all
        System.out.println(studentDao.getAllStudents());

        // delete
        // studentDao.delete(101);

    }
}