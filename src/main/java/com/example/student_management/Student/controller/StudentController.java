package com.example.student_management.Student.controller;
import com.example.student_management.Student.entity.Student;
import com.example.student_management.Student.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
@RestController
@Tag(name = "Student API", description = "Operations related to Student data")
public class StudentController {
    @Autowired
    StudentService service;
    public StudentController(StudentService service)
    {
        this.service=service;
    }

    @GetMapping("/students")
    @Operation(summary = "Get all students", description = "Fetches all student records from the database")
    public List<Student> getStudents()
    {
        return service.getStudents();
    }

    @GetMapping("/students/{id}")
    @Operation(summary = "Get student by id", description = "Fetches student record from the database based on id")
    public Student getStudentById(@PathVariable Long id)
    {
        return service.getStudentById(id);
    }

    @GetMapping("/students/by-firstname")
    @Operation(summary = "Get students by firstname", description = "Fetches students record from the database based on firstname")
    public List<Student> getStudentByFName(@RequestParam String firstName)
    {
        return service.getStudentByFName(firstName);
    }
    @GetMapping("/students/by-lastname")
    @Operation(summary = "Get students by lastname", description = "Fetches students record from the database based on lastname")
    public List<Student> getStudentByLName(@RequestParam String lastName)
    {
        return service.getStudentByLName(lastName);
    }

    @GetMapping("/students/by-email")
    @Operation(summary = "Get student by email", description = "Fetches student record from the database based on email")
    public Student getStudentByEmail(@RequestParam String email)
    {
        return service.getStudentByEmail(email);
    }

    @GetMapping("/students/by-dob")
    @Operation(summary = "Get students by DOB", description = "Fetches students record from the database based on dob")
    public List<Student> getStudentByDob(@RequestParam LocalDate dob)
    {
        return service.getStudentByDob(dob);
    }

    @GetMapping("/students/by-course")
    @Operation(summary = "Get student by course", description = "Fetches students record from the database based on course")
    public List<Student> getStudentByCourse(@RequestParam String course)
    {
        return service.getStudentByCourse(course);
    }

    @PostMapping("/students")
    @Operation(summary = "Adds new student info", description = "Adds new student info to the database")
    public void addStudent(@Valid @RequestBody Student student)
    {
        service.addStudent(student);
    }

    @PutMapping("/students/{id}")
    @Operation(summary = "Update student info", description = "updates student record from the database based on id")
    public void updateStudent(@PathVariable Long id,@Valid @RequestBody Student student) {
        service.updateStudent(id, student);
    }

    @DeleteMapping("/students/{id}")
    @Operation(summary = "Deletes student info", description = "Deletes student record from the database based on id")
    public void DeleteStudentById(@PathVariable Long id)
    {
        service.DeleteStudentById(id);
    }

}
