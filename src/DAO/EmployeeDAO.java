package DAO;
import DataBaseConnection.DBConnection;
import Model.Employee;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {
    public int create(Employee e) {
        String sql = "INSERT INTO Employee(First_Name, Last_Name, Address, Email, Tel_No, Join_Date, Dept_ID, Leave_Balance) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pst.setInt(1, e.getEmployeeId());
            pst.setString(1, e.getFirstName());
            pst.setString(2, e.getLastName());
            pst.setString(3, e.getAddress());
            pst.setString(4, e.getEmail());
            pst.setString(5, e.getTelNo());
            pst.setDate(6, Date.valueOf(e.getJoinDate()));
            pst.setInt(7, e.getDeptId());
            pst.setInt(8, e.getLeaveBalance());
            pst.executeUpdate();

            
            try (ResultSet rs = pst.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return -1;
    }

    public Employee findById(int id) {
        String sql = "SELECT * FROM Employee WHERE Employee_ID = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    Employee e = new Employee();
                    e.setEmployeeId(rs.getInt("Employee_ID"));
                    e.setFirstName(rs.getString("First_Name"));
                    e.setLastName(rs.getString("Last_Name"));
                    e.setAddress(rs.getString("Address"));
                    e.setEmail(rs.getString("Email"));
                    e.setTelNo(rs.getString("Tel_No"));
                    e.setJoinDate(rs.getDate("Join_Date").toLocalDate());
                    e.setDeptId(rs.getInt("Dept_ID"));
                    e.setLeaveBalance(rs.getInt("Leave_Balance"));
                    return e;
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    // GET all employees details(Retreive)
    public List<Employee> getAll() {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM Employee";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Employee e = new Employee();
                e.setEmployeeId(rs.getInt("Employee_ID"));
                e.setFirstName(rs.getString("First_Name"));
                e.setLastName(rs.getString("Last_Name"));
                e.setAddress(rs.getString("Address"));
                e.setEmail(rs.getString("Email"));
                e.setTelNo(rs.getString("Tel_No"));
                e.setJoinDate(rs.getDate("Join_Date").toLocalDate());
                e.setDeptId(rs.getInt("Dept_ID"));
                e.setLeaveBalance(rs.getInt("Leave_Balance"));
                list.add(e);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return list;
    }

    public boolean updateLeaveBalance(int employeeId, int newBalance) {
        String sql = "UPDATE Employee SET Leave_Balance = ? WHERE Employee_ID = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, newBalance);
            pst.setInt(2, employeeId);
            return pst.executeUpdate() > 0;

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return false;
    }
}
