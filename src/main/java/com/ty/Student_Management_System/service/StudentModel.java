package com.ty.Student_Management_System.service;

import com.ty.Student_Management_System.entity.Student;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class StudentModel {
    private long id;
    private String password;
    private String name;
    private int age;
    private String email;

}
