package com.classManager.students.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.time.LocalDate;

@Entity
public class Student {
    @Id
    private int roll;
    private String name;
    private int age;
    private LocalDate dob;

    public Student() {}
    public Student(int roll, String name, int age, LocalDate dob) {
        this.roll = roll;
        this.name = name;
        this.age = age;
        this.dob = dob;
    }

    public int getRoll() { return roll; }
    public void setRoll(int roll) { this.roll = roll; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public LocalDate getDob() { return dob; }
    public void setDob(LocalDate dob) { this.dob = dob; }
}
