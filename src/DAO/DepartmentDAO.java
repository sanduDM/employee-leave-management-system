package DAO;

import DataBaseConnection.DBConnection;
import Model.Department;   // Make sure folder name matches EXACTLY
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// Data Access Object for Department(CRUD Operations)

public class DepartmentDAO {

    // INSERT a new department
    public int create(Department dept) {
        String sql = "INSERT INTO Department (Dept_Name, Tel_No, Dept_Head) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pst.setString(1, dept.getDeptName());
            pst.setString(2, dept.getTelNo());
            pst.setString(3, dept.getDeptHead());

            pst.executeUpdate();

            ResultSet rs = pst.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);  // Return created department ID
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;  // Error
    }


    // GET all departments details (Retreive)
    public List<Department> getAll() {
        List<Department> list = new ArrayList<>();
        String sql = "SELECT * FROM Department";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {                                         //Results 
                Department d = new Department();
                d.setDeptId(rs.getInt("Dept_ID"));
                d.setDeptName(rs.getString("Dept_Name"));
                d.setTelNo(rs.getString("Tel_No"));
                d.setDeptHead(rs.getString("Dept_Head"));

                list.add(d);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }


    // UPDATE a department
    public boolean update(Department dept) {
        String sql = "UPDATE Department SET Dept_Name=?, Tel_No=?, Dept_Head=? WHERE Dept_ID=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, dept.getDeptName());
            pst.setString(2, dept.getTelNo());
            pst.setString(3, dept.getDeptHead());
            pst.setInt(4, dept.getDeptId());

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
 

    // DELETE a department
    public boolean delete(int id) {
        String sql = "DELETE FROM Department WHERE Dept_ID=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);
            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}
