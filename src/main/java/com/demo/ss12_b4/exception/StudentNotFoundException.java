package com.demo.ss12_b4.exception;

public class StudentNotFoundException extends RuntimeException {
    public StudentNotFoundException(Long id) {
        super("Khong tim thay sinh vien co id = " + id);
    }
}
