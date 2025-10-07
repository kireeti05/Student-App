package com.learning.StudentApp.controller;

import com.learning.StudentApp.model.Student;
import com.learning.StudentApp.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class StudentController {

    @Autowired
    private StudentService service;

    @GetMapping("getStudents")
    public List<Student> getStudents(){
        return service.getStudents();
    }

    @GetMapping("getStudents/{field}")
    public List<Student> getStudentsBySorting(@PathVariable String field){
        return service.getStudentsBysorting(field);
    }

    @GetMapping("getStudents/{offSet}/{pageSize}")
    public Page<Student> getStudentsByPagination(@PathVariable int offSet, @PathVariable int pageSize){
        return service.getStudentsByPagination(offSet,pageSize);
    }

    @GetMapping("getStudents/{offSet}/{pageSize}/{field}")
    public Page<Student> getStudentsByPaginationAndSort(@PathVariable int offSet, @PathVariable int pageSize, @PathVariable String field){
        return service.getStudentsByPaginationAndSort(offSet,pageSize, field);
    }

    @GetMapping("/findStudentById/")
    public Optional<Student> findStudentbyId(@RequestParam int id){
        return service.findByStudentId(id);
    }

    @PostMapping("/addStudent")
    public Student addStudent(@RequestBody Student student){
        return service.addStudent(student);
    }
}
