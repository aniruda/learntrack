package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Person;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Trainer;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.List;
import java.util.Scanner;

/**
 * Console UI. Only displays menus, reads input and calls services.
 * All business rules live in the service layer.
 */
public class Main {

    private static final String LINE = "------------------------------------------------------------";

    private final StudentService studentService = new StudentService();
    private final CourseService courseService = new CourseService();
    private final EnrollmentService enrollmentService =
            new EnrollmentService(studentService, courseService);
    private final ConsoleInput input;

    public Main(Scanner scanner) {
        this.input = new ConsoleInput(scanner);
    }

    public static void main(String[] args) {
        Main app = new Main(new Scanner(System.in));
        app.loadSampleData();
        app.run();
    }

    // ------------------------------------------------------------------ main loop

    void run() {
        System.out.println("=== Welcome to LearnTrack ===");
        boolean running = true;
        while (running) {
            printMainMenu();
            try {
                int choice = input.readInt("Choose an option: ");
                running = handleMainChoice(choice);
            } catch (InvalidInputException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (IllegalStateException e) {
                running = false; // input stream closed (e.g. piped input ended)
            }
        }
        System.out.println("Goodbye!");
    }

    private void printMainMenu() {
        System.out.println();
        System.out.println(LINE);
        System.out.println("MAIN MENU");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("4. Show People (polymorphism demo)");
        System.out.println("0. Exit");
        System.out.println(LINE);
    }

    private boolean handleMainChoice(int choice) {
        switch (choice) {
            case 1 -> studentMenu();
            case 2 -> courseMenu();
            case 3 -> enrollmentMenu();
            case 4 -> showPeopleDemo();
            case 0 -> {
                return false;
            }
            default -> System.out.println("Option not found. Please choose 0-4.");
        }
        return true;
    }

    // ------------------------------------------------------------------ students

    private void studentMenu() {
        int choice;
        do {
            System.out.println();
            System.out.println("-- Student Management --");
            System.out.println("1. Add new student");
            System.out.println("2. View all students");
            System.out.println("3. Search student by ID");
            System.out.println("4. Update student email/batch");
            System.out.println("5. Deactivate a student");
            System.out.println("0. Back");
            choice = readMenuChoice();
            try {
                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> viewAllStudents();
                    case 3 -> searchStudentById();
                    case 4 -> updateStudent();
                    case 5 -> deactivateStudent();
                    case 0, -1 -> { }
                    default -> System.out.println("Option not found.");
                }
            } catch (InvalidInputException | EntityNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (choice != 0);
    }

    private void addStudent() throws InvalidInputException {
        String firstName = input.readLine("First name: ");
        String lastName = input.readLine("Last name: ");
        String email = input.readLine("Email (press Enter to skip): ");
        String batch = input.readLine("Batch: ");

        Student student = email.isEmpty()
                ? studentService.addStudent(firstName, lastName, batch)
                : studentService.addStudent(firstName, lastName, email, batch);
        System.out.println("Student added with ID " + student.getId());
    }

    private void viewAllStudents() {
        printList("Students", studentService.listStudents());
    }

    private void searchStudentById() throws InvalidInputException, EntityNotFoundException {
        int id = input.readInt("Student ID: ");
        System.out.println(studentService.findStudentById(id));
    }

    private void updateStudent() throws InvalidInputException, EntityNotFoundException {
        int id = input.readInt("Student ID: ");
        studentService.findStudentById(id); // fail fast before asking more questions
        String email = input.readLine("New email (Enter to keep): ");
        String batch = input.readLine("New batch (Enter to keep): ");
        System.out.println("Updated: " + studentService.updateStudent(id, email, batch));
    }

    private void deactivateStudent() throws InvalidInputException, EntityNotFoundException {
        int id = input.readInt("Student ID to deactivate: ");
        studentService.deactivateStudent(id);
        System.out.println("Student " + id + " deactivated.");
    }

    // ------------------------------------------------------------------ courses

    private void courseMenu() {
        int choice;
        do {
            System.out.println();
            System.out.println("-- Course Management --");
            System.out.println("1. Add new course");
            System.out.println("2. View all courses");
            System.out.println("3. Activate a course");
            System.out.println("4. Deactivate a course");
            System.out.println("0. Back");
            choice = readMenuChoice();
            try {
                switch (choice) {
                    case 1 -> addCourse();
                    case 2 -> printList("Courses", courseService.listCourses());
                    case 3 -> changeCourseStatus(true);
                    case 4 -> changeCourseStatus(false);
                    case 0, -1 -> { }
                    default -> System.out.println("Option not found.");
                }
            } catch (InvalidInputException | EntityNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (choice != 0);
    }

    private void addCourse() throws InvalidInputException {
        String name = input.readLine("Course name: ");
        String description = input.readLine("Description: ");
        int weeks = input.readPositiveInt("Duration (weeks): ", "Duration");
        Course course = courseService.addCourse(name, description, weeks);
        System.out.println("Course added with ID " + course.getId());
    }

    private void changeCourseStatus(boolean activate) throws InvalidInputException, EntityNotFoundException {
        int id = input.readInt("Course ID: ");
        if (activate) {
            courseService.activateCourse(id);
        } else {
            courseService.deactivateCourse(id);
        }
        System.out.println("Course " + id + (activate ? " activated." : " deactivated."));
    }

    // ------------------------------------------------------------------ enrollments

    private void enrollmentMenu() {
        int choice;
        do {
            System.out.println();
            System.out.println("-- Enrollment Management --");
            System.out.println("1. Enroll a student in a course");
            System.out.println("2. View enrollments for a student");
            System.out.println("3. View all enrollments");
            System.out.println("4. Mark enrollment as COMPLETED");
            System.out.println("5. Mark enrollment as CANCELLED");
            System.out.println("0. Back");
            choice = readMenuChoice();
            try {
                switch (choice) {
                    case 1 -> enrollStudent();
                    case 2 -> viewEnrollmentsForStudent();
                    case 3 -> printList("Enrollments", enrollmentService.listEnrollments());
                    case 4 -> markEnrollment(true);
                    case 5 -> markEnrollment(false);
                    case 0, -1 -> { }
                    default -> System.out.println("Option not found.");
                }
            } catch (InvalidInputException | EntityNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (choice != 0);
    }

    private void enrollStudent() throws InvalidInputException, EntityNotFoundException {
        int studentId = input.readInt("Student ID: ");
        int courseId = input.readInt("Course ID: ");
        Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);
        System.out.println("Enrolled. Enrollment ID " + enrollment.getId());
    }

    private void viewEnrollmentsForStudent() throws InvalidInputException, EntityNotFoundException {
        int studentId = input.readInt("Student ID: ");
        printList("Enrollments for student " + studentId,
                enrollmentService.getEnrollmentsForStudent(studentId));
    }

    private void markEnrollment(boolean completed) throws InvalidInputException, EntityNotFoundException {
        int enrollmentId = input.readInt("Enrollment ID: ");
        if (completed) {
            enrollmentService.markCompleted(enrollmentId);
        } else {
            enrollmentService.markCancelled(enrollmentId);
        }
        System.out.println("Enrollment " + enrollmentId + " updated.");
    }

    // ------------------------------------------------------------------ helpers

    /** Returns -1 on invalid input so the sub-menu loops instead of exiting. */
    private int readMenuChoice() {
        try {
            return input.readInt("Choose an option: ");
        } catch (InvalidInputException e) {
            System.out.println("Error: please enter a number from the menu.");
            return -1;
        }
    }

    private void printList(String title, List<?> items) {
        System.out.println("== " + title + " ==");
        if (items.isEmpty()) {
            System.out.println("(none found)");
            return;
        }
        for (Object item : items) {
            System.out.println(item);
        }
    }

    /** Same call, different behaviour: Person reference, runtime type decides getDisplayName(). */
    private void showPeopleDemo() {
        Person[] people = {
                new Person(0, "Generic", "Person"),
                new Trainer(IdGenerator.getNextTrainerId(), "Ravi", "Kumar", "ravi@airtribe.com", "Core Java"),
                studentService.listStudents().isEmpty()
                        ? new Student(0, "Demo", "Student", "B0")
                        : studentService.listStudents().get(0)
        };
        for (Person person : people) {
            System.out.println(person.getDisplayName());
        }
    }

    private void loadSampleData() {
        try {
            studentService.addStudent("Asha", "Verma", "asha@example.com", "B1");
            studentService.addStudent("Rohit", "Singh", "B1");
            courseService.addCourse("Core Java", "Java fundamentals and OOP", 8);
            courseService.addCourse("Spring Boot", "REST APIs with Spring", 6);
        } catch (InvalidInputException e) {
            System.out.println("Could not load sample data: " + e.getMessage());
        }
    }
}
