package com.ty.Student_Management_System.repository;

import com.ty.Student_Management_System.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Studentrepository extends JpaRepository<Student,Long>  {


    Student findByNameAndPassword(String name, String password);
}

