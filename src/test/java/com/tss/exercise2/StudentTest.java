package com.tss.exercise2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    private Student student;
    private StudentService studentService;
    @BeforeEach
    void init(){
        studentService = Mockito.mock(StudentService.class);
        student = new Student(studentService);
    }

    @Test
    void getAverageMarks() {
        Mockito.when(studentService.getTotalMarks()).thenReturn(700.0);
        Mockito.when(studentService.getTotalStudents()).thenReturn(7);

        assertEquals(100, student.getAverageMarks());
    }
}