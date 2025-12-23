// Special Registration Request model 
package models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SpecialRegistrationRequest {
    private String requestId;
    private String studentId;
    private String courseCode;
    private String status;
    private String timestamp;
    private String advisorComments;

    public SpecialRegistrationRequest(String requestId, String studentId, String courseCode) {
        this.requestId = requestId;
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.status = "PENDING";
        this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        this.advisorComments = "";
    }

    public SpecialRegistrationRequest(String requestId, String studentId, String courseCode,
                                      String status, String timestamp, String advisorComments) {
        this.requestId = requestId;
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.status = status;
        this.timestamp = timestamp;
        this.advisorComments = advisorComments;
    }

    public void approve(String comments) {
        this.status = "APPROVED";
        this.advisorComments = comments;
    }

    public void deny(String comments) {
        this.status = "DENIED";
        this.advisorComments = comments;
    }

    // Getters and Setters
    public String getRequestId() {
        return requestId;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public String getAdvisorComments() {
        return advisorComments;
    }

    public void setAdvisorComments(String advisorComments) {
        this.advisorComments = advisorComments;
    }

    public String toFileString() {
        return requestId + "," + studentId + "," + courseCode + "," + status + "," +
                timestamp + "," + advisorComments;
    }
}