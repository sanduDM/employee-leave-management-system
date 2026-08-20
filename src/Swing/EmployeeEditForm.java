package Swing;

import DataBaseConnection.DBConnection;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import javax.swing.*;

public class EmployeeEditForm extends JFrame {

    private JTextField txtFn, txtLn, txtEmail, txtTel, txtJoin, txtAddress;
    private JComboBox<String> deptCombo;
    private HashMap<String, Integer> deptMap = new HashMap<>();
    public int empId;

    public EmployeeEditForm(int empId) {
        this.empId = empId;

        setTitle("Edit Employee");
        setSize(1280, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());

        // ---------------- HEADER ----------------
        JPanel header = new JPanel(new BorderLayout());
        header.setPreferredSize(new Dimension(1280, 60));
        header.setBackground(new Color(30, 144, 255));

        JLabel title = new JLabel("Edit Employee", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Georgia", Font.BOLD, 26));
        header.add(title, BorderLayout.CENTER);

        JButton btnExit = new JButton("X");
        btnExit.setPreferredSize(new Dimension(60, 60));
        btnExit.setFont(new Font("Arial", Font.BOLD, 20));
        btnExit.setBackground(new Color(220, 20, 60));
        btnExit.setForeground(Color.WHITE);
        btnExit.setFocusPainted(false);
        btnExit.setBorder(BorderFactory.createEmptyBorder());
        btnExit.addActionListener(e -> dispose());
        header.add(btnExit, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        // ---------------- MAIN PANEL ----------------
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(245, 245, 245));

        // Labels and Fields
        JLabel lblFn = new JLabel("First Name:");
        lblFn.setBounds(100, 80, 150, 30);
        panel.add(lblFn);
        txtFn = new JTextField();
        txtFn.setBounds(260, 80, 200, 30);
        panel.add(txtFn);

        JLabel lblLn = new JLabel("Last Name:");
        lblLn.setBounds(100, 130, 150, 30);
        panel.add(lblLn);
        txtLn = new JTextField();
        txtLn.setBounds(260, 130, 200, 30);
        panel.add(txtLn);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(100, 180, 150, 30);
        panel.add(lblEmail);
        txtEmail = new JTextField();
        txtEmail.setBounds(260, 180, 200, 30);
        panel.add(txtEmail);

        JLabel lblTel = new JLabel("Telephone:");
        lblTel.setBounds(100, 230, 150, 30);
        panel.add(lblTel);
        txtTel = new JTextField();
        txtTel.setBounds(260, 230, 200, 30);
        panel.add(txtTel);

        JLabel lblJoin = new JLabel("Join Date (YYYY-MM-DD):");
        lblJoin.setBounds(100, 280, 180, 30);
        panel.add(lblJoin);
        txtJoin = new JTextField();
        txtJoin.setBounds(280, 280, 180, 30);
        panel.add(txtJoin);

        JLabel lblDept = new JLabel("Department:");
        lblDept.setBounds(100, 330, 150, 30);
        panel.add(lblDept);

        deptMap = loadDepartments();
        deptCombo = new JComboBox<>(deptMap.keySet().toArray(new String[0]));
        deptCombo.setBounds(260, 330, 200, 30);
        panel.add(deptCombo);

        // ---------------- BUTTONS ----------------
        JButton btnUpdate = styledButton("Update", new Color(60, 179, 113));
        btnUpdate.setBounds(150, 420, 120, 40);
        panel.add(btnUpdate);

        JButton btnBack = styledButton("Back", new Color(220, 20, 60));
        btnBack.setBounds(300, 420, 120, 40);
        panel.add(btnBack);
        btnBack.addActionListener(e -> dispose());

        // ---------------- FOOTER ----------------
        JLabel footer = new JLabel("© 2025 LeaveEase – All rights reserved.");
        footer.setBounds(0, 630, 600, 30);
        footer.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(footer);

        add(panel, BorderLayout.CENTER);

        // ---------------- LOAD DATA ----------------
        loadEmployeeData();

        // ---------------- UPDATE LOGIC ----------------
        btnUpdate.addActionListener(e -> updateEmployee());

        setVisible(true);
    }

    private HashMap<String, Integer> loadDepartments() {
        HashMap<String, Integer> map = new HashMap<>();
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT Dept_ID, Dept_Name FROM Department";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                map.put(rs.getString("Dept_Name"), rs.getInt("Dept_ID"));
            }

            con.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return map;
    }

    private void loadEmployeeData() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM Employee WHERE Employee_ID=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                txtFn.setText(rs.getString("First_Name"));
                txtLn.setText(rs.getString("Last_Name"));
                txtEmail.setText(rs.getString("Email"));
                txtTel.setText(rs.getString("Tel_No"));
                txtJoin.setText(rs.getString("Join_Date"));

                //select department in combo box
                int deptId = rs.getInt("Dept_ID");
                for (String name : deptMap.keySet()) {
                    if (deptMap.get(name) == deptId) {
                        deptCombo.setSelectedItem(name);
                    }
                }
            }

            con.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    //Empolyee Update Method
    private void updateEmployee() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "UPDATE Employee SET First_Name=?, Last_Name=?, Email=?, Tel_No=?, Join_Date=?, Dept_ID=? WHERE Employee_ID=?";
            PreparedStatement ps = con.prepareStatement(sql);

            String deptName = deptCombo.getSelectedItem().toString();
            int deptId = deptMap.get(deptName);

            ps.setString(1, txtFn.getText());
            ps.setString(2, txtLn.getText());
            ps.setString(3, txtEmail.getText());
            ps.setString(4, txtTel.getText());
            ps.setString(5, txtJoin.getText());
            ps.setInt(6, deptId);
            ps.setInt(7, empId);

            ps.executeUpdate();
            con.close();

            JOptionPane.showMessageDialog(this, "Employee Updated Successfully!");
            dispose();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private JButton styledButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 16));
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder());
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}
