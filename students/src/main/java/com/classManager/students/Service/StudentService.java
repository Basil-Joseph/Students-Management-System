package com.classManager.students.Service;

import com.classManager.students.Entity.Student;
import com.classManager.students.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    public Student save(Student student) { return repo.save(student); }
    public Optional<Student> getByRoll(int roll) { return repo.findById(roll); }
    public List<Student> getAll() { return repo.findAll(); }
    public void delete(int roll) { repo.deleteById(roll); }
}
