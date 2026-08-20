package Model;

import java.time.LocalDate;

public class Employee {
    private int employeeId;
    private String firstName;
    private String lastName;
    private String address;
    private String email;
    private String telNo;
    private LocalDate joinDate;
    private int deptId;
    private int leaveBalance;

    public Employee() {}

    public Employee(int employeeId,String firstName, 
        String lastName, String address, String email, String telNo,
        LocalDate joinDate, int deptId, int leaveBalance) {

        this.employeeId=employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.email = email;
        this.telNo = telNo;
        this.joinDate = joinDate;
        this.deptId = deptId;
        this.leaveBalance = leaveBalance;
    }

    // getters & setters start here
    public int getEmployeeId() {
        return employeeId;
    }
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }
    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getTelNo() {
        return telNo; }
    public void setTelNo(String telNo) {
        this.telNo = telNo; }
    public LocalDate getJoinDate() {
        return joinDate; }
    public void setJoinDate(LocalDate joinDate) {
        this.joinDate = joinDate;
    }
    public int getDeptId() {
        return deptId;
    }
    public void setDeptId(int deptId) {
        this.deptId = deptId;
    }
    public int getLeaveBalance() {
        return leaveBalance;
    }
    public void setLeaveBalance(int leaveBalance) {
        this.leaveBalance = leaveBalance;
    }
}
