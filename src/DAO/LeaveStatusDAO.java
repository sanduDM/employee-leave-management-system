package DAO;

import DataBaseConnection.DBConnection;
import Model.LeaveStatus;
import java.sql.*;

public class LeaveStatusDAO {
    public boolean create(LeaveStatus ls) {
        String sql = "INSERT INTO Leave_Status(Leave_ID, Employee_ID, Status_Approval, Leave_Duration) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, ls.getLeaveId());
            pst.setInt(2, ls.getEmployeeId());
            pst.setString(3, ls.getStatusApproval());
            pst.setInt(4, ls.getLeaveDuration());
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateStatus(int leaveId, String status, int duration) {
        String sql = "UPDATE Leave_Status SET Status_Approval = ?, Leave_Duration = ? WHERE Leave_ID = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, status);
            pst.setInt(2, duration);
            pst.setInt(3, leaveId);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public LeaveStatus findByLeaveId(int leaveId) {
        String sql = "SELECT * FROM Leave_Status WHERE Employee_ID = ?";         // Corrected line Leave_ID to Employee_ID
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, leaveId);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    LeaveStatus ls = new LeaveStatus();
                    ls.setLeaveId(rs.getInt("Leave_ID"));
                    ls.setEmployeeId(rs.getInt("Employee_ID"));
                    ls.setStatusApproval(rs.getString("Status_Approval"));
                    ls.setLeaveDuration(rs.getInt("Leave_Duration"));
                    return ls;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}

