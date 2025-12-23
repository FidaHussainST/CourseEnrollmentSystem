// Administrator class extending User 
package models;

public class Administrator extends User {
    private String adminId;

    public Administrator(String userId, String name, String email, String phone, String address, String password) {
        super(userId, name, email, phone, address, password);
        this.adminId = userId;
    }

    @Override
    public String getRole() {
        return "ADMINISTRATOR";
    }

    public String getAdminId() {
        return adminId;
    }
}