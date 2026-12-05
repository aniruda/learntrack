package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.List;

public class StudentService {

    private final List<Student> students = new ArrayList<>();

    /** Add a student without email (method overloading). */
    public Student addStudent(String firstName, String lastName, String batch)
            throws InvalidInputException {
        validateNames(firstName, lastName, batch);
        Student student = new Student(IdGenerator.getNextStudentId(),
                firstName.trim(), lastName.trim(), batch.trim());
        students.add(student);
        return student;
    }

    /** Add a student with email (method overloading). */
    public Student addStudent(String firstName, String lastName, String email, String batch)
            throws InvalidInputException {
        validateNames(firstName, lastName, batch);
        validateEmail(email);
        Student student = new Student(IdGenerator.getNextStudentId(),
                firstName.trim(), lastName.trim(), email.trim(), batch.trim());
        students.add(student);
        return student;
    }

    public Student findStudentById(int id) throws EntityNotFoundException {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        throw new EntityNotFoundException("Student", id);
    }

    public List<Student> listStudents() {
        return new ArrayList<>(students);
    }

    /** Overload: list only active (or only inactive) students. */
    public List<Student> listStudents(boolean activeOnly) {
        List<Student> result = new ArrayList<>();
        for (Student student : students) {
            if (!activeOnly || student.isActive()) {
                result.add(student);
            }
        }
        return result;
    }

    public Student updateStudent(int id, String email, String batch)
            throws EntityNotFoundException, InvalidInputException {
        Student student = findStudentById(id);
        if (email != null && !email.isBlank()) {
            validateEmail(email);
            student.setEmail(email.trim());
        }
        if (batch != null && !batch.isBlank()) {
            student.setBatch(batch.trim());
        }
        return student;
    }

    /** Soft delete: keeps history, marks inactive. */
    public void deactivateStudent(int id) throws EntityNotFoundException {
        findStudentById(id).setActive(false);
    }

    /** Hard delete, for completeness. The UI uses deactivateStudent instead. */
    public void removeStudent(int id) throws EntityNotFoundException {
        students.remove(findStudentById(id));
    }

    private void validateNames(String firstName, String lastName, String batch)
            throws InvalidInputException {
        InputValidator.requireNonBlank(firstName, "First name");
        InputValidator.requireNonBlank(lastName, "Last name");
        InputValidator.requireNonBlank(batch, "Batch");
    }

    private void validateEmail(String email) throws InvalidInputException {
        if (!InputValidator.isValidEmail(email == null ? null : email.trim())) {
            throw new InvalidInputException("Invalid email format: " + email);
        }
    }
}
