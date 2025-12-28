package com.airtribe.learntrack;

import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

import java.util.Scanner;

public class Main {

    private static final StudentService studentService = new StudentService();
    private static final CourseService courseService = new CourseService();
    private static final EnrollmentService enrollmentService = new EnrollmentService();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            printMainMenu();

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        studentMenu(sc);
                        break;
                    case 2:
                        courseMenu(sc);
                        break;
                    case 3:
                        enrollmentMenu(sc);
                        break;
                    case 0:
                        System.out.println("Exiting LearnTrack...");
                        System.exit(0);
                    default:
                        System.out.println("Invalid option. Try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    // ---------------- MAIN MENU ----------------

    private static void printMainMenu() {
        System.out.println("\n===== LearnTrack Menu =====");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    // ---------------- STUDENT MENU ----------------

    private static void studentMenu(Scanner sc) {
        System.out.println("\n--- Student Management ---");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.print("Choose an option: ");

        try {
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("First Name: ");
                    String fn = sc.nextLine();

                    System.out.print("Last Name: ");
                    String ln = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Batch: ");
                    String batch = sc.nextLine();

                    studentService.addStudent(fn, ln, email, batch);
                    System.out.println("Student added successfully.");
                    break;

                case 2:
                    studentService.getAllStudents()
                            .forEach(s -> System.out.println(
                                    "ID: " + s.getId() + " | " + s.getDisplayName()));
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.println(studentService.getStudentById(id).getDisplayName());
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid number input.");
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    // ---------------- COURSE MENU ----------------

    private static void courseMenu(Scanner sc) {
        System.out.println("\n--- Course Management ---");
        System.out.println("1. Add Course");
        System.out.println("2. View All Courses");
        System.out.println("3. Deactivate Course");
        System.out.print("Choose an option: ");

        try {
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Course Name: ");
                    String name = sc.nextLine();

                    System.out.print("Description: ");
                    String desc = sc.nextLine();

                    System.out.print("Duration (weeks): ");
                    int duration = Integer.parseInt(sc.nextLine());

                    courseService.addCourse(name, desc, duration);
                    System.out.println("Course added successfully.");
                    break;

                case 2:
                    courseService.getAllCourses()
                            .forEach(c -> System.out.println(
                                    "ID: " + c.getId() +
                                            " | " + c.getCourseName() +
                                            " | Status: " + c.getStatus()));
                    break;

                case 3:
                    System.out.print("Enter Course ID: ");
                    int id = Integer.parseInt(sc.nextLine());
                    courseService.deactivateCourse(id);
                    System.out.println("Course deactivated.");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid number input.");
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    // ---------------- ENROLLMENT MENU ----------------

    private static void enrollmentMenu(Scanner sc) {
        System.out.println("\n--- Enrollment Management ---");
        System.out.println("1. Enroll Student");
        System.out.println("2. View Enrollments by Student");
        System.out.println("3. Update Enrollment Status");
        System.out.print("Choose an option: ");

        try {
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Student ID: ");
                    int studentId = Integer.parseInt(sc.nextLine());

                    System.out.print("Course ID: ");
                    int courseId = Integer.parseInt(sc.nextLine());

                    enrollmentService.enrollStudent(studentId, courseId);
                    System.out.println("Enrollment successful.");
                    break;

                case 2:
                    System.out.print("Student ID: ");
                    int sid = Integer.parseInt(sc.nextLine());

                    enrollmentService.getEnrollmentsByStudent(sid)
                            .forEach(e -> System.out.println(
                                    "Enrollment ID: " + e.getId() +
                                            " | Course ID: " + e.getCourseId() +
                                            " | Status: " + e.getStatus()));
                    break;

                case 3:
                    System.out.print("Enrollment ID: ");
                    int eid = Integer.parseInt(sc.nextLine());

                    System.out.print("Status (ACTIVE / COMPLETED / CANCELLED): ");
                    EnrollmentStatus status =
                            EnrollmentStatus.valueOf(sc.nextLine().toUpperCase());

                    enrollmentService.updateEnrollmentStatus(eid, status);
                    System.out.println("Enrollment status updated.");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid status value.");
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
