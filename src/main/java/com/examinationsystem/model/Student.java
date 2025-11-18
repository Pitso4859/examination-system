package com.examinationsystem.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "students")
public class Student extends User {
    private String studentId;
    private String department;
    private LocalDate enrollmentDate;
    private Integer semester;

    // Constructors
    public Student() {
        super();
        this.setRole(UserRole.STUDENT);
    }

    public Student(String email, String password, String firstName, String lastName,
                   String studentId, String department) {
        super(email, password, firstName, lastName, UserRole.STUDENT);
        this.studentId = studentId;
        this.department = department;
        this.enrollmentDate = LocalDate.now();
        this.semester = 1;
    }

    // Getters and Setters
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public LocalDate getEnrollmentDate() { return enrollmentDate; }
    public void setEnrollmentDate(LocalDate enrollmentDate) { this.enrollmentDate = enrollmentDate; }
    public Integer getSemester() { return semester; }
    public void setSemester(Integer semester) { this.semester = semester; }
}