package com.learning.StudentApp.service;

import com.learning.StudentApp.model.Student;
import com.learning.StudentApp.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepo repo;

    public List<Student> getStudents(){
        return repo.findAll();
    }

    public Optional<Student> findByStudentId(int id) {
        return repo.findById(id);
    }

    public Student addStudent(Student student) {
        return repo.save(student);
    }

    public List<Student> getStudentsBysorting(String field){
        return repo.findAll(Sort.by(Sort.Direction.ASC, field));
    }

    public Page<Student> getStudentsByPagination(int offSet, int pageSize){
        return repo.findAll(PageRequest.of(offSet,pageSize));
    }

    public Page<Student> getStudentsByPaginationAndSort(int offSet, int pageSize, String field){
        return repo.findAll(PageRequest.of(offSet,pageSize).withSort(Sort.by(field)));
    }
}
