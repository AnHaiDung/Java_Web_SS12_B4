package com.demo.ss12_b4.service;

import com.demo.ss12_b4.exception.StudentNotFoundException;
import com.demo.ss12_b4.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    private final List<Student> students = new ArrayList<>();
    private Long nextId = 4L;

    public StudentService() {
        students.add(new Student(1L, "SV001", "Nguyen Van An", "Java Web", 8.0));
        students.add(new Student(2L, "SV002", "Tran Thi Binh", "Backend", 7.5));
        students.add(new Student(3L, "SV003", "Le Minh Cuong", "Frontend", 8.6));
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public Student getStudentById(Long id) {
        for (Student student : students) {
            if (student.getId().equals(id)) {
                return student;
            }
        }
        throw new StudentNotFoundException(id);
    }

    public Student createStudent(Student student) {
        student.setId(nextId);
        nextId++;
        students.add(student);
        return student;
    }

    public Student updateStudent(Long id, Student newStudent) {
        Student student = getStudentById(id);
        student.setStudentCode(newStudent.getStudentCode());
        student.setFullName(newStudent.getFullName());
        student.setMajor(newStudent.getMajor());
        student.setGpa(newStudent.getGpa());
        return student;
    }

    public String deleteStudent(Long id) {
        Student student = getStudentById(id);
        students.remove(student);
        return "Da xoa sinh vien co id = " + id;
    }
}
