package com.example.student_management.Student.service;

import com.example.student_management.Student.entity.Student;
import com.example.student_management.Student.exception.StudentNotFoundException;
import com.example.student_management.Student.repository.StudentRepo;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    @Autowired
    StudentRepo repo;
    public StudentService(StudentRepo repo)
    {
        this.repo=repo;
    }

    public List<Student> getStudents() {
        List<Student> students= repo.findAll();
        if(students.isEmpty())
        {
            System.out.println("No student are present");
        }
        return students;
    }


    public Student getStudentById(Long id) {
        return repo.findById(id).orElseThrow(()->new StudentNotFoundException("Student not found with ID: " + id));
    }

    public void addStudent(Student student) {
        Optional<Student> existing = repo.findByEmail(student.getEmail());
        if (existing.isPresent()) {
            throw new RuntimeException("Student with this email already exists!"); // or create DuplicateStudentException
        }
        repo.save(student);
    }

    public void updateStudent(Long id, Student student) {
        Student existingStudent = repo.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with ID: " + id));

        existingStudent.setFirstName(student.getFirstName());
        existingStudent.setLastName(student.getLastName());
        existingStudent.setCourse(student.getCourse());
        existingStudent.setEmail(student.getEmail());
        existingStudent.setDob(student.getDob());

        repo.save(existingStudent);
    }

    public void DeleteStudentById(Long id) {
        if(!repo.existsById(id))
        {
            throw new StudentNotFoundException("Cannot delete, Student not found with ID: " + id);
        }
        repo.deleteById(id);
    }

    public List<Student> getStudentByFName(String firstName) {
        List<Student> students = repo.findByFirstNameIgnoreCase(firstName);
        if (students.isEmpty()) {
            throw new StudentNotFoundException("No students found with firstname: " + firstName);
        }
        return students;
    }

    public List<Student> getStudentByLName(String lastName) {
        List<Student> students = repo.findByLastNameIgnoreCase(lastName);
        if (students.isEmpty()) {
            throw new StudentNotFoundException("No students found with lastname: " + lastName);
        }
        return students;
    }

    public List<Student> getStudentByCourse(String course) {
        List<Student> students = repo.findByCourseIgnoreCase(course);
        if (students.isEmpty()) {
            throw new StudentNotFoundException("No students found for course: " + course);
        }
        return students;
    }
    public Student getStudentByEmail(String email) {
        return repo.findByEmail(email)
                .orElseThrow(() -> new StudentNotFoundException("No students found with email: " + email));
    }

    public List<Student> getStudentByDob(LocalDate dob) {
        List<Student> students = repo.findByDob(dob);
        if (students.isEmpty()) {
            throw new StudentNotFoundException("No students found with DOB: " + dob);
        }
        return students;
    }
}
