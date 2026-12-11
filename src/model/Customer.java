package model;

public class Customer {
    private int userID;
    private String username;
    private String address;
    private double salary;
    private String email;
    private String postalCode;

    public Customer(int userID, String username, String address, double salary, String email, String postalCode){
        setValues(userID, username, address, salary, email, postalCode);
    }
    private void setValues(int userID,String username,String address,double salary,String email,String postalCode){
        setUserID(userID);
        setUsername(username);
        setAddress(address);
        setSalary(salary);
        setEmail(email);
        setPostalCode(postalCode);
    }
    public void setUserID(int userID) {
        this.userID = userID;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public int getUserID() {
        return userID;
    }

    public String getUsername() {
        return username;
    }

    public String getAddress() {
        return address;
    }

    public double getSalary() {
        return salary;
    }

    public String getEmail() {
        return email;
    }

    public String getPostalCode() {
        return postalCode;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "userID=" + userID +
                ", username='" + username + '\'' +
                ", address='" + address + '\'' +
                ", salary=" + salary +
                ", email='" + email + '\'' +
                ", postalCode='" + postalCode + '\'' +
                '}';
    }
}
