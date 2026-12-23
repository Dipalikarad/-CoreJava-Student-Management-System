package model;

public class Admin extends Person {

    private int adminId;

    public Admin(int adminId, String name, String email,
                 String mobileNumber, String address) {

        super(name, email, mobileNumber, address);
        this.adminId = adminId;
    }

    public int getAdminId() {
        return adminId;
    }

    public void setAdminId(int adminId) {
        this.adminId = adminId;
    }

    @Override
    public void displayRole() {
        System.out.println("I am an Admin.");
    }
}