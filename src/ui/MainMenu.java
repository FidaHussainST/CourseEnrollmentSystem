// Main Menu navigation 
package ui;

import managers.*;
import models.*;
import storage.FileHandler;
import java.util.Scanner;

public class MainMenu {
    private UserManager userManager;
    private CourseManager courseManager;
    private EnrollmentManager enrollmentManager;
    private RequestManager requestManager;
    private FileHandler fileHandler;
    private Scanner scanner;

    public MainMenu() {
        this.userManager = new UserManager();
        this.courseManager = new CourseManager();
        this.enrollmentManager = new EnrollmentManager(courseManager, userManager);
        this.requestManager = new RequestManager(enrollmentManager, courseManager, userManager);
        this.fileHandler = new FileHandler();
        this.scanner = new Scanner(System.in);

        // Load data from files
        fileHandler.loadAllData(userManager, courseManager, requestManager);
    }

    public void start() {
        System.out.println("===========================================");
        System.out.println("  Course Enrollment Management System");
        System.out.println("===========================================");

        while (true) {
            System.out.println("\n1. Login");
            System.out.println("2. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    login();
                    break;
                case "2":
                    // Save data before exit
                    fileHandler.saveAllData(userManager, courseManager, requestManager);
                    System.out.println("Data saved. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private void login() {
        System.out.print("\nEnter User ID: ");
        String userId = scanner.nextLine().trim();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine().trim();

        User user = userManager.authenticateUser(userId, password);

        if (user == null) {
            System.out.println("Invalid credentials. Please try again.");
            return;
        }

        System.out.println("\nWelcome, " + user.getName() + "!");

        // Route to appropriate menu based on role
        switch (user.getRole()) {
            case "STUDENT":
                StudentMenu studentMenu = new StudentMenu((Student) user, userManager,
                        courseManager, enrollmentManager,
                        requestManager, fileHandler);
                studentMenu.display();
                break;
            case "ADVISOR":
                AdvisorMenu advisorMenu = new AdvisorMenu((Advisor) user, userManager,
                        courseManager, enrollmentManager,
                        requestManager, fileHandler);
                advisorMenu.display();
                break;
            case "ADMINISTRATOR":
                AdministratorMenu adminMenu = new AdministratorMenu((Administrator) user,
                        userManager, courseManager,
                        enrollmentManager,
                        requestManager, fileHandler);
                adminMenu.display();
                break;
        }
    }
}