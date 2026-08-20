package Model;


public class LeaveStatus {
    private int leaveId;
    private int employeeId;
    private String statusApproval; // Pending / Approved / Rejected
    private int leaveDuration;

    public LeaveStatus() {}
    public LeaveStatus(int leaveId, int employeeId, String statusApproval, int leaveDuration) {
        this.leaveId = leaveId;
        this.employeeId = employeeId;
        this.statusApproval = statusApproval;
        this.leaveDuration = leaveDuration;
    }

    // getters/setters
    public int getLeaveId() {
        return leaveId;
    }
    public void setLeaveId(int leaveId) {
        this.leaveId = leaveId;
    }
    public int getEmployeeId() {
        return employeeId;
    }
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }
    public String getStatusApproval() {
        return statusApproval;
    }
    public void setStatusApproval(String statusApproval) {
        this.statusApproval = statusApproval;
    }
    public int getLeaveDuration() {
        return leaveDuration;
    }
    public void setLeaveDuration(int leaveDuration) {
        this.leaveDuration = leaveDuration;
    }
}
