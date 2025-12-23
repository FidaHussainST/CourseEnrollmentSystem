// Student class extending User 
package models;

import java.util.ArrayList;
import java.util.List;

public class Student extends User {
    private String studentId;
    private List<String> registeredCourses;
    private List<String> completedCourses;

    public Student(String userId, String name, String email, String phone, String address, String password) {
        super(userId, name, email, phone, address, password);
        this.studentId = userId;
        this.registeredCourses = new ArrayList<>();
        this.completedCourses = new ArrayList<>();
    }

    @Override
    public String getRole() {
        return "STUDENT";
    }

    public String getStudentId() {
        return studentId;
    }

    public List<String> getRegisteredCourses() {
        return registeredCourses;
    }

    public void setRegisteredCourses(List<String> registeredCourses) {
        this.registeredCourses = registeredCourses;
    }

    public List<String> getCompletedCourses() {
        return completedCourses;
    }

    public void setCompletedCourses(List<String> completedCourses) {
        this.completedCourses = completedCourses;
    }

    public void addRegisteredCourse(String courseCode) {
        if (!registeredCourses.contains(courseCode)) {
            registeredCourses.add(courseCode);
        }
    }

    public void removeRegisteredCourse(String courseCode) {
        registeredCourses.remove(courseCode);
    }

    public void addCompletedCourse(String courseCode) {
        if (!completedCourses.contains(courseCode)) {
            completedCourses.add(courseCode);
        }
    }

    @Override
    public String toFileString() {
        String registered = String.join(";", registeredCourses);
        String completed = String.join(";", completedCourses);
        return super.toFileString() + "," + registered + "," + completed;
    }
}