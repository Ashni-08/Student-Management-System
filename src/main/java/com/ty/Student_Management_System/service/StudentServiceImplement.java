package com.ty.Student_Management_System.service;

import com.ty.Student_Management_System.entity.Student;

import java.util.List;

public interface StudentServiceImplement {
    StudentModel register(StudentModel student00000Model);
    void login(StudentModel studentModel);
    Student StudentFind(Long id);
    Student update ( StudentModel studentModel, Long id);
    List<Student> getList();
    void delete(Long id);

}
