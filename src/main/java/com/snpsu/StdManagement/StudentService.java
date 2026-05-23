package com.snpsu.StdManagement;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepo repo;
    public StudentService(StudentRepo repo){
        this.repo=repo;
    }
    public List<Student> getAll(){
        return repo.findAll();
    }
    // fetch stds by id
    public Student getBy(Long id){
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Student not found") );
    }
    // this method will save std into db
    public void save(Student student){
        repo.save(student);
    }
    // this method will dlt std based on id
    public void delete(Long id){
        repo.deleteById(id);
    }
}
