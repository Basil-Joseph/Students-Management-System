package com.classManager.students.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.classManager.students.Entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {}
