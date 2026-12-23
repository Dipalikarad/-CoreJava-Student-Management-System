package model;

public class Person {

    private String name;
    private String email;
    private String mobileNumber;
    private String address;

    // Constructor
    public Person(String name, String email,
                  String mobileNumber, String address) {

        this.name = name;
        this.email = email;
        this.mobileNumber = mobileNumber;
        this.address = address;
    }

    // Method for Method Overriding
    public void displayRole() {

        System.out.println("I am a Person.");
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}