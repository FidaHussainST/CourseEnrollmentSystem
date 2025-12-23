// Handles file reading/writing for data persistence 
package storage;

import models.*;
import managers.*;
import java.io.*;
import java.util.*;

public class FileHandler {
    private static final String DATA_DIR = "data/";
    private static final String STUDENTS_FILE = DATA_DIR + "students.txt";
    private static final String ADVISORS_FILE = DATA_DIR + "advisors.txt";
    private static final String ADMINISTRATORS_FILE = DATA_DIR + "administrators.txt";
    private static final String COURSES_FILE = DATA_DIR + "courses.txt";
    private static final String REQUESTS_FILE = DATA_DIR + "requests.txt";

    public FileHandler() {
        createDataDirectory();
    }

    private void createDataDirectory() {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    // Load all data
    public void loadAllData(UserManager userManager, CourseManager courseManager,
                            RequestManager requestManager) {
        loadStudents(userManager);
        loadAdvisors(userManager);
        loadAdministrators(userManager);
        loadCourses(courseManager);
        loadRequests(requestManager);
    }

    // Save all data
    public void saveAllData(UserManager userManager, CourseManager courseManager,
                            RequestManager requestManager) {
        saveStudents(userManager.getAllStudents());
        saveAdvisors(userManager.getAllAdvisors());
        saveAdministrators(userManager.getAllAdministrators());
        saveCourses(courseManager.getAllCourses());
        saveRequests(requestManager.getAllRequests());
    }

    // Load Students
    private void loadStudents(UserManager userManager) {
        List<Student> students = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(STUDENTS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",", -1);
                if (parts.length >= 6) {
                    Student student = new Student(parts[0], parts[1], parts[2],
                            parts[3], parts[4], parts[5]);

                    if (parts.length > 6 && !parts[6].isEmpty()) {
                        List<String> registered = new ArrayList<>(Arrays.asList(parts[6].split(";")));
                        student.setRegisteredCourses(registered);
                    }

                    if (parts.length > 7 && !parts[7].isEmpty()) {
                        List<String> completed = new ArrayList<>(Arrays.asList(parts[7].split(";")));
                        student.setCompletedCourses(completed);
                    }

                    students.add(student);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Students file not found. Starting with empty data.");
        } catch (IOException e) {
            System.out.println("Error loading students: " + e.getMessage());
        }
        userManager.setStudents(students);
    }

    // Save Students
    private void saveStudents(List<Student> students) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(STUDENTS_FILE))) {
            for (Student student : students) {
                pw.println(student.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Error saving students: " + e.getMessage());
        }
    }

    // Load Advisors
    private void loadAdvisors(UserManager userManager) {
        List<Advisor> advisors = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(ADVISORS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",", -1);
                if (parts.length >= 6) {
                    Advisor advisor = new Advisor(parts[0], parts[1], parts[2],
                            parts[3], parts[4], parts[5]);

                    if (parts.length > 6 && !parts[6].isEmpty()) {
                        List<String> assigned = new ArrayList<>(Arrays.asList(parts[6].split(";")));
                        advisor.setAssignedStudents(assigned);
                    }

                    advisors.add(advisor);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Advisors file not found. Starting with empty data.");
        } catch (IOException e) {
            System.out.println("Error loading advisors: " + e.getMessage());
        }
        userManager.setAdvisors(advisors);
    }

// Save Advisors
private void saveAdvisors(List<Advisor> advisors) {
    try (PrintWriter pw = new PrintWriter(new FileWriter(ADVISORS_FILE))) {
        for (Advisor advisor : advisors) {
            pw.println(advisor.toFileString());
        }
    } catch (IOException e) {
        System.out.println("Error saving advisors: " + e.getMessage());
    }
}

// Load Administrators
private void loadAdministrators(UserManager userManager) {
    List<Administrator> administrators = new ArrayList<>();
    try (BufferedReader br = new BufferedReader(new FileReader(ADMINISTRATORS_FILE))) {
        String line;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",", -1);
            if (parts.length >= 6) {
                Administrator admin = new Administrator(parts[0], parts[1], parts[2],
                        parts[3], parts[4], parts[5]);
                administrators.add(admin);
            }
        }
    } catch (FileNotFoundException e) {
        System.out.println("Administrators file not found. Starting with empty data.");
    } catch (IOException e) {
        System.out.println("Error loading administrators: " + e.getMessage());
    }
    userManager.setAdministrators(administrators);
}

// Save Administrators
private void saveAdministrators(List<Administrator> administrators) {
    try (PrintWriter pw = new PrintWriter(new FileWriter(ADMINISTRATORS_FILE))) {
        for (Administrator admin : administrators) {
            pw.println(admin.toFileString());
        }
    } catch (IOException e) {
        System.out.println("Error saving administrators: " + e.getMessage());
    }
}

// Load Courses
private void loadCourses(CourseManager courseManager) {
    List<Course> courses = new ArrayList<>();
    try (BufferedReader br = new BufferedReader(new FileReader(COURSES_FILE))) {
        String line;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",", -1);
            if (parts.length >= 7) {
                Course course = new Course(parts[0], parts[1], parts[2], parts[3],
                        Integer.parseInt(parts[4]), parts[5],
                        Integer.parseInt(parts[6]));

                if (parts.length > 7 && !parts[7].isEmpty()) {
                    List<String> prerequisites = new ArrayList<>(Arrays.asList(parts[7].split(";")));
                    course.setPrerequisites(prerequisites);
                }

                if (parts.length > 8 && !parts[8].isEmpty()) {
                    List<String> enrolled = new ArrayList<>(Arrays.asList(parts[8].split(";")));
                    course.setEnrolledStudents(enrolled);
                }

                courses.add(course);
            }
        }
    } catch (FileNotFoundException e) {
        System.out.println("Courses file not found. Starting with empty data.");
    } catch (IOException e) {
        System.out.println("Error loading courses: " + e.getMessage());
    }
    courseManager.setCourses(courses);
}

// Save Courses
private void saveCourses(List<Course> courses) {
    try (PrintWriter pw = new PrintWriter(new FileWriter(COURSES_FILE))) {
        for (Course course : courses) {
            pw.println(course.toFileString());
        }
    } catch (IOException e) {
        System.out.println("Error saving courses: " + e.getMessage());
    }
}

// Load Requests
private void loadRequests(RequestManager requestManager) {
    List<SpecialRegistrationRequest> requests = new ArrayList<>();
    try (BufferedReader br = new BufferedReader(new FileReader(REQUESTS_FILE))) {
        String line;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",", -1);
            if (parts.length >= 6) {
                SpecialRegistrationRequest request = new SpecialRegistrationRequest(
                        parts[0], parts[1], parts[2], parts[3], parts[4], parts[5]
                );
                requests.add(request);
            }
        }
    } catch (FileNotFoundException e) {
        System.out.println("Requests file not found. Starting with empty data.");
    } catch (IOException e) {
        System.out.println("Error loading requests: " + e.getMessage());
    }
    requestManager.setRequests(requests);
}

// Save Requests
private void saveRequests(List<SpecialRegistrationRequest> requests) {
    try (PrintWriter pw = new PrintWriter(new FileWriter(REQUESTS_FILE))) {
        for (SpecialRegistrationRequest request : requests) {
            pw.println(request.toFileString());
        }
    } catch (IOException e) {
        System.out.println("Error saving requests: " + e.getMessage());
    }
}
}