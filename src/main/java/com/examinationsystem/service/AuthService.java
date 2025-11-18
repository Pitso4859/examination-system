package com.examinationsystem.service;

import com.examinationsystem.dto.SignupDTO;
import com.examinationsystem.model.Lecturer;
import com.examinationsystem.model.Student;
import com.examinationsystem.model.User;
import com.examinationsystem.model.UserRole;
import com.examinationsystem.repository.LecturerRepository;
import com.examinationsystem.repository.StudentRepository;
import com.examinationsystem.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final StudentRepository studentRepository;
    private final LecturerRepository lecturerRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, StudentRepository studentRepository,
                       LecturerRepository lecturerRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.studentRepository = studentRepository;
        this.lecturerRepository = lecturerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public boolean emailExists(String email) {
        return userRepository.existsByEmail(email);
    }

    public boolean studentIdExists(String studentId) {
        return studentRepository.existsByStudentId(studentId);
    }

    public boolean employeeIdExists(String employeeId) {
        return lecturerRepository.existsByEmployeeId(employeeId);
    }

    public User registerUser(SignupDTO signupDTO) {
        if (!signupDTO.getPassword().equals(signupDTO.getConfirmPassword())) {
            throw new IllegalArgumentException("Passwords do not match");
        }

        if (emailExists(signupDTO.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        String encodedPassword = passwordEncoder.encode(signupDTO.getPassword());

        if (signupDTO.getRole() == UserRole.STUDENT) {
            if (studentIdExists(signupDTO.getStudentId())) {
                throw new IllegalArgumentException("Student ID already exists");
            }

            Student student = new Student(
                    signupDTO.getEmail(),
                    encodedPassword,
                    signupDTO.getFirstName(),
                    signupDTO.getLastName(),
                    signupDTO.getStudentId(),
                    signupDTO.getDepartment()
            );
            return studentRepository.save(student);

        } else if (signupDTO.getRole() == UserRole.LECTURER) {
            if (employeeIdExists(signupDTO.getEmployeeId())) {
                throw new IllegalArgumentException("Employee ID already exists");
            }

            Lecturer lecturer = new Lecturer(
                    signupDTO.getEmail(),
                    encodedPassword,
                    signupDTO.getFirstName(),
                    signupDTO.getLastName(),
                    signupDTO.getEmployeeId(),
                    signupDTO.getDepartment(),
                    signupDTO.getQualification()
            );
            lecturer.setSpecialization(signupDTO.getSpecialization());
            return lecturerRepository.save(lecturer);
        }

        throw new IllegalArgumentException("Invalid user role");
    }
}