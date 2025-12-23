package ui;

import managers.*;
import models.*;
import storage.FileHandler;
import java.util.*;

public class AdvisorMenu {
    private Advisor advisor;
    private UserManager userManager;
    private CourseManager courseManager;
    private EnrollmentManager enrollmentManager;
    private RequestManager requestManager;
    private FileHandler fileHandler;
    private Scanner scanner;

    public AdvisorMenu(Advisor advisor, UserManager userManager, CourseManager courseManager,
                       EnrollmentManager enrollmentManager, RequestManager requestManager,
                       FileHandler fileHandler) {
        this.advisor = advisor;
        this.userManager = userManager;
        this.courseManager = courseManager;
        this.enrollmentManager = enrollmentManager;
        this.requestManager = requestManager;
        this.fileHandler = fileHandler;
        this.scanner = new Scanner(System.in);
    }

    public void display() {
        while (true) {
            System.out.println("\n========== Advisor Menu ==========");
            System.out.println("1. View Registered Students");
            System.out.println("2. View Student's Registered Courses");
            System.out.println("3. View Pending Special Registration Requests");
            System.out.println("4. Approve Special Registration Request");
            System.out.println("5. Deny Special Registration Request");
            System.out.println("6. Logout");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    viewRegisteredStudents();
                    break;
                case "2":
                    viewStudentCourses();
                    break;
                case "3":
                    viewPendingRequests();
                    break;
                case "4":
                    approveRequest();
                    break;
                case "5":
                    denyRequest();
                    break;
                case "6":
                    fileHandler.saveAllData(userManager, courseManager, requestManager);
                    System.out.println("Logged out successfully.");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private void viewRegisteredStudents() {
        System.out.println("\n========== Registered Students ==========");
        List<Student> students = userManager.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }

        for (Student student : students) {
            System.out.println("\nStudent ID: " + student.getUserId());
            System.out.println("Name: " + student.getName());
            System.out.println("Email: " + student.getEmail());
            System.out.println("Phone: " + student.getPhone());
            System.out.println("Registered Courses: " + student.getRegisteredCourses().size());
            System.out.println("--------------------------------------");
        }
    }

    private void viewStudentCourses() {
        System.out.print("\nEnter Student ID: ");
        String studentId = scanner.nextLine().trim();

        Student student = userManager.getStudent(studentId);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("\n========== Courses for " + student.getName() + " ==========");
        List<Course> courses = enrollmentManager.getStudentCourses(studentId);

        if (courses.isEmpty()) {
            System.out.println("Student is not registered for any courses.");
            return;
        }

        for (Course course : courses) {
            System.out.println("\nCourse Code: " + course.getCourseCode());
            System.out.println("Title: " + course.getCourseTitle());
            System.out.println("Credits: " + course.getCredits());
            System.out.println("Schedule: " + course.getSchedule());
            System.out.println("--------------------------------------");
        }
    }

    private void viewPendingRequests() {
        System.out.println("\n========== Pending Special Registration Requests ==========");
        List<SpecialRegistrationRequest> requests = requestManager.getPendingRequests();

        if (requests.isEmpty()) {
            System.out.println("No pending requests.");
            return;
        }

        for (SpecialRegistrationRequest request : requests) {
            Student student = userManager.getStudent(request.getStudentId());
            Course course = courseManager.getCourse(request.getCourseCode());

            System.out.println("\nRequest ID: " + request.getRequestId());
            System.out.println("Student: " + (student != null ? student.getName() : request.getStudentId()));
            System.out.println("Student ID: " + request.getStudentId());
            System.out.println("Course: " + (course != null ? course.getCourseTitle() : request.getCourseCode()));
            System.out.println("Course Code: " + request.getCourseCode());
            System.out.println("Submitted: " + request.getTimestamp());
            System.out.println("--------------------------------------");
        }
    }

    private void approveRequest() {
        System.out.print("\nEnter Request ID to approve: ");
        String requestId = scanner.nextLine().trim();

        System.out.print("Enter comments (optional): ");
        String comments = scanner.nextLine().trim();

        String result = requestManager.approveRequest(requestId, comments);
        System.out.println(result);

        if (result.contains("approved")) {
            fileHandler.saveAllData(userManager, courseManager, requestManager);
        }
    }

    private void denyRequest() {
        System.out.print("\nEnter Request ID to deny: ");
        String requestId = scanner.nextLine().trim();

        System.out.print("Enter reason for denial: ");
        String comments = scanner.nextLine().trim();

        String result = requestManager.denyRequest(requestId, comments);
        System.out.println(result);

        if (result.contains("denied")) {
            fileHandler.saveAllData(userManager, courseManager, requestManager);
        }
    }
}