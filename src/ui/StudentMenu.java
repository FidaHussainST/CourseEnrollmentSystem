package ui;

import managers.*;
import models.*;
import storage.FileHandler;
import java.util.*;

public class StudentMenu {
    private Student student;
    private UserManager userManager;
    private CourseManager courseManager;
    private EnrollmentManager enrollmentManager;
    private RequestManager requestManager;
    private FileHandler fileHandler;
    private Scanner scanner;

    public StudentMenu(Student student, UserManager userManager, CourseManager courseManager,
                       EnrollmentManager enrollmentManager, RequestManager requestManager,
                       FileHandler fileHandler) {
        this.student = student;
        this.userManager = userManager;
        this.courseManager = courseManager;
        this.enrollmentManager = enrollmentManager;
        this.requestManager = requestManager;
        this.fileHandler = fileHandler;
        this.scanner = new Scanner(System.in);
    }

    public void display() {
        while (true) {
            System.out.println("\n========== Student Menu ==========");
            System.out.println("1. View Available Courses");
            System.out.println("2. Register for Course");
            System.out.println("3. View Registered Courses");
            System.out.println("4. Drop Course");
            System.out.println("5. View Schedule");
            System.out.println("6. Update Personal Information");
            System.out.println("7. Submit Special Registration Request");
            System.out.println("8. View Special Registration Requests");
            System.out.println("9. List All Prerequisites for a Course");
            System.out.println("10. Logout");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    viewAvailableCourses();
                    break;
                case "2":
                    registerForCourse();
                    break;
                case "3":
                    viewRegisteredCourses();
                    break;
                case "4":
                    dropCourse();
                    break;
                case "5":
                    viewSchedule();
                    break;
                case "6":
                    updatePersonalInfo();
                    break;
                case "7":
                    submitSpecialRequest();
                    break;
                case "8":
                    viewSpecialRequests();
                    break;
                case "9":
                    listAllPrerequisites();
                    break;
                case "10":
                    fileHandler.saveAllData(userManager, courseManager, requestManager);
                    System.out.println("Logged out successfully.");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private void viewAvailableCourses() {
        System.out.println("\n========== Available Courses ==========");
        List<Course> courses = courseManager.getAllCourses();

        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }

        for (Course course : courses) {
            int availableSeats = course.getCapacity() - course.getCurrentEnrollment();
            System.out.println("\nCourse Code: " + course.getCourseCode());
            System.out.println("Title: " + course.getCourseTitle());
            System.out.println("Description: " + course.getDescription());
            System.out.println("Instructor ID: " + course.getInstructorId());
            System.out.println("Credits: " + course.getCredits());
            System.out.println("Schedule: " + course.getSchedule());
            System.out.println("Available Seats: " + availableSeats + "/" + course.getCapacity());
            System.out.println("Prerequisites: " +
                    (course.getPrerequisites().isEmpty() ? "None" :
                            String.join(", ", course.getPrerequisites())));
            System.out.println("--------------------------------------");
        }
    }

    private void registerForCourse() {
        System.out.print("\nEnter Course Code to register: ");
        String courseCode = scanner.nextLine().trim().toUpperCase();

        String result = enrollmentManager.enrollStudent(student.getUserId(), courseCode);
        System.out.println(result);

        if (result.startsWith("Successfully")) {
            fileHandler.saveAllData(userManager, courseManager, requestManager);
        }
    }

    private void viewRegisteredCourses() {
        System.out.println("\n========== Registered Courses ==========");
        List<Course> courses = enrollmentManager.getStudentCourses(student.getUserId());

        if (courses.isEmpty()) {
            System.out.println("You are not registered for any courses.");
            return;
        }

        for (Course course : courses) {
            System.out.println("\nCourse Code: " + course.getCourseCode());
            System.out.println("Title: " + course.getCourseTitle());
            System.out.println("Instructor ID: " + course.getInstructorId());
            System.out.println("Credits: " + course.getCredits());
            System.out.println("Schedule: " + course.getSchedule());
            System.out.println("--------------------------------------");
        }
    }

    private void dropCourse() {
        System.out.print("\nEnter Course Code to drop: ");
        String courseCode = scanner.nextLine().trim().toUpperCase();

        String result = enrollmentManager.dropCourse(student.getUserId(), courseCode);
        System.out.println(result);

        if (result.startsWith("Successfully")) {
            fileHandler.saveAllData(userManager, courseManager, requestManager);
        }
    }

    private void viewSchedule() {
        System.out.println("\n========== Your Schedule ==========");
        List<Course> courses = enrollmentManager.getStudentCourses(student.getUserId());

        if (courses.isEmpty()) {
            System.out.println("No courses scheduled.");
            return;
        }

        for (Course course : courses) {
            System.out.println(course.getCourseCode() + " - " + course.getCourseTitle() +
                    " | " + course.getSchedule());
        }
    }

    private void updatePersonalInfo() {
        System.out.println("\n========== Update Personal Information ==========");
        System.out.println("Current Information:");
        System.out.println("Name: " + student.getName());
        System.out.println("Email: " + student.getEmail());
        System.out.println("Phone: " + student.getPhone());
        System.out.println("Address: " + student.getAddress());

        System.out.println("\nWhat would you like to update?");
        System.out.println("1. Phone");
        System.out.println("2. Address");
        System.out.println("3. Email");
        System.out.println("4. Cancel");
        System.out.print("Choose an option: ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                System.out.print("Enter new phone number: ");
                String phone = scanner.nextLine().trim();
                student.setPhone(phone);
                System.out.println("Phone updated successfully.");
                fileHandler.saveAllData(userManager, courseManager, requestManager);
                break;
            case "2":
                System.out.print("Enter new address: ");
                String address = scanner.nextLine().trim();
                student.setAddress(address);
                System.out.println("Address updated successfully.");
                fileHandler.saveAllData(userManager, courseManager, requestManager);
                break;
            case "3":
                System.out.print("Enter new email: ");
                String email = scanner.nextLine().trim();
                student.setEmail(email);
                System.out.println("Email updated successfully.");
                fileHandler.saveAllData(userManager, courseManager, requestManager);
                break;
            case "4":
                System.out.println("Update cancelled.");
                break;
            default:
                System.out.println("Invalid option.");
        }
    }

    private void submitSpecialRequest() {
        System.out.print("\nEnter Course Code for special registration: ");
        String courseCode = scanner.nextLine().trim().toUpperCase();

        String result = requestManager.submitRequest(student.getUserId(), courseCode);
        System.out.println(result);

        if (result.contains("successfully")) {
            fileHandler.saveAllData(userManager, courseManager, requestManager);
        }
    }

    private void viewSpecialRequests() {
        System.out.println("\n========== Your Special Registration Requests ==========");
        List<SpecialRegistrationRequest> requests = requestManager.getRequestsByStudent(student.getUserId());

        if (requests.isEmpty()) {
            System.out.println("You have no special registration requests.");
            return;
        }

        for (SpecialRegistrationRequest request : requests) {
            System.out.println("\nRequest ID: " + request.getRequestId());
            System.out.println("Course Code: " + request.getCourseCode());
            System.out.println("Status: " + request.getStatus());
            System.out.println("Submitted: " + request.getTimestamp());
            if (!request.getAdvisorComments().isEmpty()) {
                System.out.println("Advisor Comments: " + request.getAdvisorComments());
            }
            System.out.println("--------------------------------------");
        }
    }

    private void listAllPrerequisites() {
        System.out.print("\nEnter Course Code: ");
        String courseCode = scanner.nextLine().trim().toUpperCase();

        Course course = courseManager.getCourse(courseCode);
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }

        Set<String> visited = new HashSet<>();
        List<String> allPrerequisites = enrollmentManager.listAllPrerequisites(courseCode, visited);

        System.out.println("\n========== All Prerequisites for " + courseCode + " ==========");
        if (allPrerequisites.isEmpty()) {
            System.out.println("This course has no prerequisites.");
        } else {
            for (String prereq : allPrerequisites) {
                Course prereqCourse = courseManager.getCourse(prereq);
                if (prereqCourse != null) {
                    System.out.println(prereq + " - " + prereqCourse.getCourseTitle());
                }
            }
        }
    }
}