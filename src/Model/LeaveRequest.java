package Model;
import java.time.LocalDate;

public class LeaveRequest {
    private int leaveId;
    private String leaveType;
    private String reason;
    private LocalDate applyDate;
    private LocalDate startDate;
    private LocalDate endDate;
    private int employeeId;
    private int deptId;

    public LeaveRequest() {}

    public LeaveRequest(String leaveType, String reason, LocalDate applyDate, LocalDate startDate, LocalDate endDate, int employeeId, int deptId) {
        this.leaveType = leaveType;
        this.reason = reason;
        this.applyDate = applyDate;
        this.startDate = startDate;
        this.endDate = endDate;
        this.employeeId = employeeId;
        this.deptId = deptId;
    }

    // getters/setters
    public int getLeaveId() {
        return leaveId;
    }
    public void setLeaveId(int leaveId) {
        this.leaveId = leaveId;
    }
    public String getLeaveType() {
        return leaveType;
    }
    public void setLeaveType(String leaveType) {
        this.leaveType = leaveType;
    }
    public String getReason() {
        return reason; }
    public void setReason(String reason) {
        this.reason = reason;
    }
    public LocalDate getApplyDate() {
        return applyDate;
    }
    public void setApplyDate(LocalDate applyDate) {
        this.applyDate = applyDate;
    }
    public LocalDate getStartDate() {
        return startDate;
    }
    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }
    public LocalDate getEndDate() {
        return endDate;
    }
    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
    public int getEmployeeId() {
        return employeeId;
    }
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }
    public int getDeptId() {
        return deptId;
    }
    public void setDeptId(int deptId) {
        this.deptId = deptId;
    }
}
