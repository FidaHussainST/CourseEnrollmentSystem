// Advisor class extending User 
package models;

import java.util.ArrayList;
import java.util.List;

public class Advisor extends User {
    private String advisorId;
    private List<String> assignedStudents;

    public Advisor(String userId, String name, String email, String phone, String address, String password) {
        super(userId, name, email, phone, address, password);
        this.advisorId = userId;
        this.assignedStudents = new ArrayList<>();
    }

    @Override
    public String getRole() {
        return "ADVISOR";
    }

    public String getAdvisorId() {
        return advisorId;
    }

    public List<String> getAssignedStudents() {
        return assignedStudents;
    }

    public void setAssignedStudents(List<String> assignedStudents) {
        this.assignedStudents = assignedStudents;
    }

    public void addAssignedStudent(String studentId) {
        if (!assignedStudents.contains(studentId)) {
            assignedStudents.add(studentId);
        }
    }

    @Override
    public String toFileString() {
        String assigned = String.join(";", assignedStudents);
        return super.toFileString() + "," + assigned;
    }
}