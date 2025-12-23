// Administrator Menu interface 
package ui;

import managers.*;
import models.*;
import storage.FileHandler;
import java.util.*;

public class AdministratorMenu {
    private Administrator administrator;
    private UserManager userManager;
    private CourseManager courseManager;
    private EnrollmentManager enrollmentManager;
    private RequestManager requestManager;
    private FileHandler fileHandler;
    private Scanner scanner;

    public AdministratorMenu(Administrator administrator, UserManager userManager,
                             CourseManager courseManager, EnrollmentManager enrollmentManager,
                             RequestManager requestManager, FileHandler fileHandler) {
        this.administrator = administrator;
        this.userManager = userManager;
        this.courseManager = courseManager;
        this.enrollmentManager = enrollmentManager;
        this.requestManager = requestManager;
        this.fileHandler = fileHandler;
        this.scanner = new Scanner(System.in);
    }

    public void display() {
        while (true) {
            System.out.println("\n========== Administrator Menu ==========");
            System.out.println("1. Add Course");
            System.out.println("2. Remove Course");
            System.out.println("3. Update Course");
            System.out.println("4. View All Courses");
            System.out.println("5. Add User");
            System.out.println("6. Remove User");
            System.out.println("7. View All Users");
            System.out.println("8. View System Statistics");
            System.out.println("9. Logout");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addCourse();
                    break;
                case "2":
                    removeCourse();
                    break;
                case "3":
                    updateCourse();
                    break;
                case "4":
                    viewAllCourses();
                    break;
                case "5":
                    addUser();
                    break;
                case "6":
                    removeUser();
                    break;
                case "7":
                    viewAllUsers();
                    break;
                case "8":
                    viewSystemStatistics();
                    break;
                case "9":
                    fileHandler.saveAllData(userManager, courseManager, requestManager);
                    System.out.println("Logged out successfully.");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private void addCourse() {
        System.out.println("\n========== Add New Course ==========");

        System.out.print("Course Code: ");
        String courseCode = scanner.nextLine().trim().toUpperCase();

        System.out.print("Course Title: ");
        String title = scanner.nextLine().trim();

        System.out.print("Description: ");
        String description = scanner.nextLine().trim();

        System.out.print("Instructor ID: ");
        String instructorId = scanner.nextLine().trim();

        System.out.print("Capacity: ");
        int capacity = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Schedule (e.g., MW 10:00-11:30): ");
        String schedule = scanner.nextLine().trim();

        System.out.print("Credits: ");
        int credits = Integer.parseInt(scanner.nextLine().trim());

        Course course = new Course(courseCode, title, description, instructorId,
                capacity, schedule, credits);

        System.out.print("Prerequisites (comma-separated, or press Enter for none): ");
        String prereqInput = scanner.nextLine().trim();
        if (!prereqInput.isEmpty()) {
            List<String> prerequisites = Arrays.asList(prereqInput.split(","));
            for (int i = 0; i < prerequisites.size(); i++) {
                prerequisites.set(i, prerequisites.get(i).trim().toUpperCase());
            }
            course.setPrerequisites(prerequisites);
        }

        if (courseManager.addCourse(course)) {
            System.out.println("Course added successfully.");
            fileHandler.saveAllData(userManager, courseManager, requestManager);
        } else {
            System.out.println("Course with this code already exists.");
        }
    }

    private void removeCourse() {
        System.out.print("\nEnter Course Code to remove: ");
        String courseCode = scanner.nextLine().trim().toUpperCase();

        Course course = courseManager.getCourse(courseCode);
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }

        if (!course.getEnrolledStudents().isEmpty()) {
            System.out.println("Warning: This course has " + course.getCurrentEnrollment() +
                    " enrolled students.");
            System.out.print("Are you sure you want to remove it? (yes/no): ");
            String confirm = scanner.nextLine().trim().toLowerCase();
            if (!confirm.equals("yes")) {
                System.out.println("Course removal cancelled.");
                return;
            }
        }

        if (courseManager.removeCourse(courseCode)) {
            System.out.println("Course removed successfully.");
            fileHandler.saveAllData(userManager, courseManager, requestManager);
        } else {
            System.out.println("Failed to remove course.");
        }
    }

    private void updateCourse() {
        System.out.print("\nEnter Course Code to update: ");
        String courseCode = scanner.nextLine().trim().toUpperCase();

        Course course = courseManager.getCourse(courseCode);
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }

        System.out.println("\nCurrent Course Information:");
        System.out.println("Title: " + course.getCourseTitle());
        System.out.println("Description: " + course.getDescription());
        System.out.println("Instructor ID: " + course.getInstructorId());
        System.out.println("Capacity: " + course.getCapacity());
        System.out.println("Schedule: " + course.getSchedule());
        System.out.println("Credits: " + course.getCredits());

        System.out.println("\nWhat would you like to update?");
        System.out.println("1. Title");
        System.out.println("2. Description");
        System.out.println("3. Instructor ID");
        System.out.println("4. Capacity");
        System.out.println("5. Schedule");
        System.out.println("6. Credits");
        System.out.println("7. Cancel");
        System.out.print("Choose an option: ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                System.out.print("Enter new title: ");
                course.setCourseTitle(scanner.nextLine().trim());
                break;
            case "2":
                System.out.print("Enter new description: ");
                course.setDescription(scanner.nextLine().trim());
                break;
            case "3":
                System.out.print("Enter new instructor ID: ");
                course.setInstructorId(scanner.nextLine().trim());
                break;
            case "4":
                System.out.print("Enter new capacity: ");
                int newCapacity = Integer.parseInt(scanner.nextLine().trim());
                if (newCapacity < course.getCurrentEnrollment()) {
                    System.out.println("Cannot set capacity lower than current enrollment (" +
                            course.getCurrentEnrollment() + ").");
                    return;
                }
                course.setCapacity(newCapacity);
                break;
            case "5":
                System.out.print("Enter new schedule: ");
                course.setSchedule(scanner.nextLine().trim());
                break;
            case "6":
                System.out.print("Enter new credits: ");
                course.setCredits(Integer.parseInt(scanner.nextLine().trim()));
                break;
            case "7":
                System.out.println("Update cancelled.");
                return;
            default:
                System.out.println("Invalid option.");
                return;
        }

        if (courseManager.updateCourse(course)) {
            System.out.println("Course updated successfully.");
            fileHandler.saveAllData(userManager, courseManager, requestManager);
        } else {
            System.out.println("Failed to update course.");
        }
    }

    private void viewAllCourses() {
        System.out.println("\n========== All Courses ==========");
        List<Course> courses = courseManager.getAllCourses();

        if (courses.isEmpty()) {
            System.out.println("No courses in the system.");
            return;
        }

        for (Course course : courses) {
            System.out.println("\nCourse Code: " + course.getCourseCode());
            System.out.println("Title: " + course.getCourseTitle());
            System.out.println("Description: " + course.getDescription());
            System.out.println("Instructor ID: " + course.getInstructorId());
            System.out.println("Credits: " + course.getCredits());
            System.out.println("Schedule: " + course.getSchedule());
            System.out.println("Enrollment: " + course.getCurrentEnrollment() + "/" + course.getCapacity());
            System.out.println("Prerequisites: " +
                    (course.getPrerequisites().isEmpty() ? "None" :
                            String.join(", ", course.getPrerequisites())));
            System.out.println("--------------------------------------");
        }
    }

    private void addUser() {
        System.out.println("\n========== Add New User ==========");
        System.out.println("1. Add Student");
        System.out.println("2. Add Advisor");
        System.out.println("3. Add Administrator");
        System.out.println("4. Cancel");
        System.out.print("Choose user type: ");

        String choice = scanner.nextLine().trim();

        System.out.print("\nUser ID: ");
        String userId = scanner.nextLine().trim();

        System.out.print("Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Email: ");
        String email = scanner.nextLine().trim();

        System.out.print("Phone: ");
        String phone = scanner.nextLine().trim();

        System.out.print("Address: ");
        String address = scanner.nextLine().trim();

        System.out.print("Password: ");
        String password = scanner.nextLine().trim();

        User user = null;

        switch (choice) {
            case "1":
                user = new Student(userId, name, email, phone, address, password);
                break;
            case "2":
                user = new Advisor(userId, name, email, phone, address, password);
                break;
            case "3":
                user = new Administrator(userId, name, email, phone, address, password);
                break;
            case "4":
                System.out.println("Operation cancelled.");
                return;
            default:
                System.out.println("Invalid option.");
                return;
        }

        if (userManager.addUser(user)) {
            System.out.println("User added successfully.");
            fileHandler.saveAllData(userManager, courseManager, requestManager);
        } else {
            System.out.println("User with this ID already exists.");
        }
    }

    private void removeUser() {
        System.out.println("\n========== Remove User ==========");
        System.out.println("1. Remove Student");
        System.out.println("2. Remove Advisor");
        System.out.println("3. Remove Administrator");
        System.out.println("4. Cancel");
        System.out.print("Choose user type: ");

        String choice = scanner.nextLine().trim();
        String role = "";

        switch (choice) {
            case "1":
                role = "STUDENT";
                break;
            case "2":
                role = "ADVISOR";
                break;
            case "3":
                role = "ADMINISTRATOR";
                break;
            case "4":
                System.out.println("Operation cancelled.");
                return;
            default:
                System.out.println("Invalid option.");
                return;
        }

        System.out.print("Enter User ID to remove: ");
        String userId = scanner.nextLine().trim();

        if (userId.equals(administrator.getUserId())) {
            System.out.println("Cannot remove yourself.");
            return;
        }

        System.out.print("Are you sure you want to remove this user? (yes/no): ");
        String confirm = scanner.nextLine().trim().toLowerCase();

        if (!confirm.equals("yes")) {
            System.out.println("Operation cancelled.");
            return;
        }

        if (userManager.removeUser(userId, role)) {
            System.out.println("User removed successfully.");
            fileHandler.saveAllData(userManager, courseManager, requestManager);
        } else {
            System.out.println("User not found.");
        }
    }

    private void viewAllUsers() {
        System.out.println("\n========== All Users ==========");

        System.out.println("\n--- Students ---");
        List<Student> students = userManager.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students.");
        } else {
            for (Student student : students) {
                System.out.println("ID: " + student.getUserId() + " | Name: " + student.getName() +
                        " | Email: " + student.getEmail());
            }
        }

        System.out.println("\n--- Advisors ---");
        List<Advisor> advisors = userManager.getAllAdvisors();
        if (advisors.isEmpty()) {
            System.out.println("No advisors.");
        } else {
            for (Advisor advisor : advisors) {
                System.out.println("ID: " + advisor.getUserId() + " | Name: " + advisor.getName() +
                        " | Email: " + advisor.getEmail());
            }
        }

        System.out.println("\n--- Administrators ---");
        List<Administrator> administrators = userManager.getAllAdministrators();
        if (administrators.isEmpty()) {
            System.out.println("No administrators.");
        } else {
            for (Administrator admin : administrators) {
                System.out.println("ID: " + admin.getUserId() + " | Name: " + admin.getName() +
                        " | Email: " + admin.getEmail());
            }
        }
    }

    private void viewSystemStatistics() {
        System.out.println("\n========== System Statistics ==========");

        int totalStudents = userManager.getAllStudents().size();
        int totalAdvisors = userManager.getAllAdvisors().size();
        int totalAdministrators = userManager.getAllAdministrators().size();
        int totalCourses = courseManager.getAllCourses().size();

        System.out.println("Total Students: " + totalStudents);
        System.out.println("Total Advisors: " + totalAdvisors);
        System.out.println("Total Administrators: " + totalAdministrators);
        System.out.println("Total Courses: " + totalCourses);

        // Course enrollment statistics
        int totalEnrollments = 0;
        int fullCourses = 0;

        for (Course course : courseManager.getAllCourses()) {
            totalEnrollments += course.getCurrentEnrollment();
            if (!course.hasAvailableSeats()) {
                fullCourses++;
            }
        }

        System.out.println("Total Enrollments: " + totalEnrollments);
        System.out.println("Full Courses: " + fullCourses);

        if (totalCourses > 0) {
            double avgEnrollment = (double) totalEnrollments / totalCourses;
            System.out.printf("Average Enrollment per Course: %.2f\n", avgEnrollment);
        }

        // Request statistics
        int pendingRequests = requestManager.getPendingRequests().size();
        int totalRequests = requestManager.getAllRequests().size();

        System.out.println("\nTotal Special Requests: " + totalRequests);
        System.out.println("Pending Requests: " + pendingRequests);

        System.out.println("--------------------------------------");
    }
}