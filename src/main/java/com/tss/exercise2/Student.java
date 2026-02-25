package com.tss.exercise2;

public class Student {
    private final StudentService service;

    public Student(StudentService service){
        this.service = service;
    }

    double getAverageMarks(){
        return service.getTotalMarks() / service.getTotalStudents();
    }
}
