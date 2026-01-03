package com.ty.Student_Management_System.service;

import com.ty.Student_Management_System.Exceptionhandler.UserNotFound;
import com.ty.Student_Management_System.Exceptionhandler.Validation;
import com.ty.Student_Management_System.entity.Student;
import com.ty.Student_Management_System.repository.Studentrepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class StudentService implements StudentServiceImplement {
    private Studentrepository studentrepository;

    public StudentService(Studentrepository studentrepository) {
        this.studentrepository = studentrepository;
    }


    @Override
    public StudentModel register(StudentModel studentModel) {
        List<String> error = new ArrayList<>();
        Student student = new Student();
        student.setName(studentModel.getName());
        student.setEmail(studentModel.getEmail());
        student.setId(studentModel.getId());
        student.setPassword(studentModel.getPassword());
        student.setAge(studentModel.getAge());
        studentrepository.save(student);
        return studentModel;
    }


    @Override
    public void login(StudentModel studentModel) {
List<String>error=new ArrayList<>();
Student student=studentrepository.findByNameAndPassword(studentModel.getName(),studentModel.getPassword());
if(student==null){
    error.add("invalid mailId or Password");
}
if(!error.isEmpty()){
    throw new Validation(error,"error");
}
    }

    @Override
    public Student StudentFind(Long id) {
        return null;
    }

    @Override
     public Student update(StudentModel studentModel, Long id) {
       List<String>error=new ArrayList<>();
       if(studentModel.getName()==null || studentModel.getName().isEmpty()){
           error.add("Error");
       }

       if(!error.isEmpty()){
           throw new Validation(error,"error");
       }
        Student sample = studentrepository.findById(id).orElseThrow(() -> new UserNotFound("clint not found "+id));
        sample.setName(studentModel.getName());
        sample.setPassword(studentModel.getPassword());
        sample.setEmail(studentModel.getEmail());
        return studentrepository.save(sample);
    }
    public Student find(Long id) {
        return studentrepository.findById(id).orElseThrow(()-> new UserNotFound("client not found "+ id));

    }





    @Override
    public List<Student> getList() {
        return List.of();
    }

    @Override
    public void delete(Long id) {

        if (!studentrepository.existsById(id)){
            throw new UserNotFound("User not found with id: " + id);
        }
        studentrepository.deleteById(id);
    }

}
