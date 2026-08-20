package Swing;

import DataBaseConnection.DBConnection;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import javax.swing.*;

public class EmployeeForm extends JFrame {

    private JTextField txtFn, txtLn, txtAddress, txtEmail, txtTel, txtJoin;
    private JComboBox<String> deptCombo;
    private HashMap<String, Integer> deptData;

    public EmployeeForm() {
        setTitle("ELMS - Employee Form");
        setSize(1280, 800);               //window size (destktop mode)
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());

        // ---------------- HEADER ----------------
        JPanel header = new JPanel(new BorderLayout());
        header.setPreferredSize(new Dimension(1280, 60));
        header.setBackground(new Color(30, 144, 255));

        JLabel title = new JLabel("Add New Employee", SwingConstants.CENTER);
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
        btnExit.addActionListener(e -> dispose());                        //back to previous window
        header.add(btnExit, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        // ---------------- MAIN PANEL ----------------
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(245, 245, 245));

        int xLabel = 100, xField = 300, widthLabel = 180, widthField = 200, y = 100, gap = 60;

        // First Name
        JLabel lblFn = new JLabel("First Name:");
        lblFn.setBounds(xLabel, y, widthLabel, 30);
        panel.add(lblFn);
        txtFn = new JTextField();
        txtFn.setBounds(xField, y, widthField, 30);
        panel.add(txtFn);

        // Last Name
        y += gap;
        JLabel lblLn = new JLabel("Last Name:");
        lblLn.setBounds(xLabel, y, widthLabel, 30);
        panel.add(lblLn);
        txtLn = new JTextField();
        txtLn.setBounds(xField, y, widthField, 30);
        panel.add(txtLn);

        // Address
        y += gap;
        JLabel lblAddress = new JLabel("Address:");
        lblAddress.setBounds(xLabel, y, widthLabel, 30);
        panel.add(lblAddress);
        txtAddress = new JTextField();
        txtAddress.setBounds(xField, y, widthField, 30);
        panel.add(txtAddress);

        // Email
        y += gap;
        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(xLabel, y, widthLabel, 30);
        panel.add(lblEmail);
        txtEmail = new JTextField();
        txtEmail.setBounds(xField, y, widthField, 30);
        panel.add(txtEmail);

        // Tel No
        y += gap;
        JLabel lblTel = new JLabel("Tel No:");
        lblTel.setBounds(xLabel, y, widthLabel, 30);
        panel.add(lblTel);
        txtTel = new JTextField();
        txtTel.setBounds(xField, y, widthField, 30);
        panel.add(txtTel);

        // Join Date
        y += gap;
        JLabel lblJoin = new JLabel("Join Date (YYYY-MM-DD):");
        lblJoin.setBounds(xLabel, y, widthLabel + 50, 30);
        panel.add(lblJoin);
        txtJoin = new JTextField();
        txtJoin.setBounds(xField, y, widthField, 30);
        panel.add(txtJoin);

        // Department
        y += gap;
        JLabel lblDept = new JLabel("Department:");
        lblDept.setBounds(xLabel, y, widthLabel, 30);
        panel.add(lblDept);

        deptData = loadDepartments();
        deptCombo = new JComboBox<>(deptData.keySet().toArray(new String[0]));
        deptCombo.setBounds(xField, y, widthField, 30);
        panel.add(deptCombo);

        // Buttons
        y += gap + 20;
        JButton btnSave = styledButton("Save", new Color(60, 179, 113));
        btnSave.setBounds(xLabel + 50, y, 120, 40);
        panel.add(btnSave);

        JButton btnBack = styledButton("Back", new Color(220, 20, 60));
        btnBack.setBounds(xField + 50, y, 120, 40);
        panel.add(btnBack);
        btnBack.addActionListener(e -> dispose());

        btnSave.addActionListener(e -> saveEmployee());

        // Footer
        JLabel footer = new JLabel("© 2025 LeaveEase – All rights reserved.", SwingConstants.CENTER);
        footer.setBounds(0, 700, 1280, 30);
        panel.add(footer);

        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    private void saveEmployee() {
        try {
            if (!txtJoin.getText().matches("\\d{4}-\\d{2}-\\d{2}")) {
                JOptionPane.showMessageDialog(this, "Invalid date format! Use YYYY-MM-DD");
                return;
            }

            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO Employee (First_Name, Last_Name, Address, Email, Tel_No, Join_Date, Dept_ID) " +
                           "VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            int deptId = deptData.get(deptCombo.getSelectedItem().toString());

            ps.setString(1, txtFn.getText());
            ps.setString(2, txtLn.getText());
            ps.setString(3, txtAddress.getText());
            ps.setString(4, txtEmail.getText());
            ps.setString(5, txtTel.getText());
            ps.setString(6, txtJoin.getText());
            ps.setInt(7, deptId);

            ps.executeUpdate();
            con.close();

            JOptionPane.showMessageDialog(this, "Employee Added Successfully!");
            dispose();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private HashMap<String, Integer> loadDepartments() {
        HashMap<String, Integer> map = new HashMap<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT Dept_ID, Dept_Name FROM Department");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                map.put(rs.getString("Dept_Name"), rs.getInt("Dept_ID"));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading departments: " + e.getMessage());
        }
        return map;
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
