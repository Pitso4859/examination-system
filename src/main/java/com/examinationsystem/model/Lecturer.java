package com.examinationsystem.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "lecturers")
public class Lecturer extends User {
    private String employeeId;
    private String department;
    private String qualification;
    private String specialization;

    // Constructors
    public Lecturer() {
        super();
        this.setRole(UserRole.LECTURER);
    }

    public Lecturer(String email, String password, String firstName, String lastName,
                    String employeeId, String department, String qualification) {
        super(email, password, firstName, lastName, UserRole.LECTURER);
        this.employeeId = employeeId;
        this.department = department;
        this.qualification = qualification;
    }

    // Getters and Setters
    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getQualification() { return qualification; }
    public void setQualification(String qualification) { this.qualification = qualification; }
    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
}