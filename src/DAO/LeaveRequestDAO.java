package DAO;
import DataBaseConnection.DBConnection;
import Model.LeaveRequest;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LeaveRequestDAO {

    // INSERT a new leave request
    public int create(LeaveRequest lr) {
        String sql = "INSERT INTO Leave_Request(Leave_Type, Reason, Apply_Date, Leave_Starting_Date, Leave_Ending_Date, Employee_ID, Dept_ID) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pst.setString(1, lr.getLeaveType());
            pst.setString(2, lr.getReason());
            pst.setDate(3, Date.valueOf(lr.getApplyDate()));
            pst.setDate(4, Date.valueOf(lr.getStartDate()));
            pst.setDate(5, Date.valueOf(lr.getEndDate()));
            pst.setInt(6, lr.getEmployeeId());
            pst.setInt(7, lr.getDeptId());
            pst.executeUpdate();
            try (ResultSet rs = pst.getGeneratedKeys()) {
                if (rs.next())
                    return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    // GET all leave requests details(Retreive)
    public List<LeaveRequest> getAll() {
        List<LeaveRequest> list = new ArrayList<>();
        String sql = "SELECT * FROM Leave_Request";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                LeaveRequest lr = new LeaveRequest();
                lr.setLeaveId(rs.getInt("Leave_ID"));
                lr.setLeaveType(rs.getString("Leave_Type"));
                lr.setReason(rs.getString("Reason"));
                lr.setApplyDate(rs.getDate("Apply_Date").toLocalDate());
                lr.setStartDate(rs.getDate("Leave_Starting_Date").toLocalDate());
                lr.setEndDate(rs.getDate("Leave_Ending_Date").toLocalDate());
                lr.setEmployeeId(rs.getInt("Employee_ID"));
                lr.setDeptId(rs.getInt("Dept_ID"));
                list.add(lr);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // FIND leave request by ID
    public LeaveRequest findById(int id) {
        String sql = "SELECT * FROM Leave_Request WHERE Leave_ID = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    LeaveRequest lr = new LeaveRequest();
                    lr.setLeaveId(rs.getInt("Leave_ID"));
                    lr.setLeaveType(rs.getString("Leave_Type"));
                    lr.setReason(rs.getString("Reason"));
                    lr.setApplyDate(rs.getDate("Apply_Date").toLocalDate());
                    lr.setStartDate(rs.getDate("Leave_Starting_Date").toLocalDate());
                    lr.setEndDate(rs.getDate("Leave_Ending_Date").toLocalDate());
                    lr.setEmployeeId(rs.getInt("Employee_ID"));
                    lr.setDeptId(rs.getInt("Dept_ID"));
                    return lr;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}

