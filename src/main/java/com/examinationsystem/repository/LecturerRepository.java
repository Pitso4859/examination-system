package com.examinationsystem.repository;

import com.examinationsystem.model.Lecturer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface LecturerRepository extends JpaRepository<Lecturer, Long> {
    Optional<Lecturer> findByEmployeeId(String employeeId);
    boolean existsByEmployeeId(String employeeId);
}