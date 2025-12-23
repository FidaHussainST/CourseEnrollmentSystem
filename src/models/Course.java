// Course class definition 
package models;

import java.util.ArrayList;
import java.util.List;

public class Course {
    private String courseCode;
    private String courseTitle;
    private String description;
    private String instructorId;
    private int capacity;
    private String schedule;
    private List<String> prerequisites;
    private List<String> enrolledStudents;
    private int credits;

    public Course(String courseCode, String courseTitle, String description, String instructorId,
                  int capacity, String schedule, int credits) {
        this.courseCode = courseCode;
        this.courseTitle = courseTitle;
        this.description = description;
        this.instructorId = instructorId;
        this.capacity = capacity;
        this.schedule = schedule;
        this.credits = credits;
        this.prerequisites = new ArrayList<>();
        this.enrolledStudents = new ArrayList<>();
    }

    public boolean hasAvailableSeats() {
        return enrolledStudents.size() < capacity;
    }

    public boolean addStudent(String studentId) {
        if (hasAvailableSeats() && !enrolledStudents.contains(studentId)) {
            enrolledStudents.add(studentId);
            return true;
        }
        return false;
    }

    public boolean removeStudent(String studentId) {
        return enrolledStudents.remove(studentId);
    }

    public boolean hasPrerequisites() {
        return !prerequisites.isEmpty();
    }

    // Getters and Setters
    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    public void setCourseTitle(String courseTitle) {
        this.courseTitle = courseTitle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getInstructorId() {
        return instructorId;
    }

    public void setInstructorId(String instructorId) {
        this.instructorId = instructorId;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getSchedule() {
        return schedule;
    }

    public void setSchedule(String schedule) {
        this.schedule = schedule;
    }

    public List<String> getPrerequisites() {
        return prerequisites;
    }

    public void setPrerequisites(List<String> prerequisites) {
        this.prerequisites = prerequisites;
    }

    public List<String> getEnrolledStudents() {
        return enrolledStudents;
    }

    public void setEnrolledStudents(List<String> enrolledStudents) {
        this.enrolledStudents = enrolledStudents;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public int getCurrentEnrollment() {
        return enrolledStudents.size();
    }

    public String toFileString() {
        String prereqStr = String.join(";", prerequisites);
        String enrolledStr = String.join(";", enrolledStudents);
        return courseCode + "," + courseTitle + "," + description + "," + instructorId + "," +
                capacity + "," + schedule + "," + credits + "," + prereqStr + "," + enrolledStr;
    }
}