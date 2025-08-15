package com.example.student_management.Student.repository;

import com.example.student_management.Student.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepo extends JpaRepository<Student, Long> {
    List<Student> findByFirstNameIgnoreCase(String firstName);
    List<Student> findByLastNameIgnoreCase(String LastName);
    List<Student> findByCourseIgnoreCase(String course);
    Optional<Student> findByEmail(String email);
    List<Student> findByDob(LocalDate dob);

}
