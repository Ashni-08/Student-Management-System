

package com.ty.Student_Management_System.controller;

import com.ty.Student_Management_System.Exceptionhandler.Validation;
import com.ty.Student_Management_System.entity.Student;
import com.ty.Student_Management_System.service.StudentModel;
import com.ty.Student_Management_System.service.StudentService;
import com.ty.Student_Management_System.Response.Responsehandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/employee")
public class Studentcontroller {

    private final StudentService studentService;

    public Studentcontroller(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody StudentModel model) {
        StudentModel saved = studentService.register(model);
        return Responsehandler.generate(saved, "User registered successfully", HttpStatus.OK);
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String>deleteById(@PathVariable Long id){
        studentService.delete (id);
        return ResponseEntity.ok("User with ID " +id+" deleted successfully.");

    }


    @GetMapping("/list")
    public ResponseEntity<List<Student>> getList() {
        List<Student> sampleList = studentService.getList();
        return ResponseEntity.ok(sampleList);
    }

    @PutMapping("list/{id}")
    public ResponseEntity<Responsehandler> update(@RequestBody StudentModel studentModel, @PathVariable("id")Long id){


            studentService.update(studentModel,id);
            return Responsehandler.generate(null,"User registered successfully",HttpStatus.OK);

    }

    @GetMapping("/users/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        Student user = studentService.find(id);
        return ResponseEntity.ok(user);
    }

    @PostMapping ("/login")
    public ResponseEntity<?>login(@RequestBody StudentModel studentModel){

            studentService.login(studentModel);
            return Responsehandler.generate(null,"login successful",HttpStatus.OK);

    }
    @ExceptionHandler(value = Validation.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<?> handleValidation(Validation e) {
        return Responsehandler.generate(e.getError(), "failed", HttpStatus.BAD_REQUEST);
    }


}