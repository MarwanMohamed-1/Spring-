package com.example.demo.DAO;

import com.example.demo.Entity.Student;

import java.util.List;

public interface StudentDAO {
    public void save(Student student);
    public Student findById(long Id);
    List<Student> findAll();
    List<Student> findByLastName(String lastname);
    void update(Student student);
    void delete(long id);
    int deleteAll();
}
