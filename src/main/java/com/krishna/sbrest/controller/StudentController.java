package com.krishna.sbrest.controller;

import com.krishna.sbrest.bean.Student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    //http://localhost:8080/student

    @GetMapping("/student")
    public Student getStudent() {
        // Create and return a Student object using a constructor
        Student student = new Student(5, "Gopi", "krishna");
        return student;

    }
    //http://localhost:8080/students
    @GetMapping("/students")
    public List<Student> getStudents(){
        List<Student> students = new ArrayList<Student> ();
        students.add(new Student(5, "Gopi", "krishna"));
        students.add(new Student(6, "Gowri", "Prasanna"));
        students.add(new Student(7, "Ravi", "Kumar"));
        students.add(new Student(8, "Mani", "Varam"));
        students.add(new Student(9, "Hema", "vijaya Lakshni"));
        return students;

    }

    //Spring Boot REST API with Path Variable
    //{id} - URI templete variable
    //http://localhost:8080/students/1/gopi/krishna

    @GetMapping("/students/{id}/{first-name}/{last-name}")
    public Student studentPathVariable(@PathVariable("id") int studentid,
                                       @PathVariable("first-name") String firstname,
                                       @PathVariable("last-name") String lastname) {
        return new Student(studentid, firstname, lastname);
    }
    //Spring Boot REST API with Request Param
    //http://localhost:8080/students/query?id=2
    @GetMapping("students/query")
    public Student studentRequestVariable(@RequestParam int id){
        return new Student(id, "Gopi", "krishna");
    }

}
