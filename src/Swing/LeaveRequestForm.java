package Swing;

import DataBaseConnection.DBConnection;
import java.awt.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import javax.swing.*;

public class LeaveRequestForm extends JFrame {

    private JTextField txtEmp, txtReason;
    private JComboBox<String> comboDept, comboType;
    private HashMap<String, String> deptMap;
    private JSpinner spinnerApply, spinnerStart, spinnerEnd;

    public LeaveRequestForm() {
        setTitle("ELMS - Leave Request Form");
        setSize(1280, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // ---------- HEADER ----------
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(30, 144, 255));
        header.setPreferredSize(new Dimension(1280, 60));

        JLabel lblTitle = new JLabel("Submit Leave Request", SwingConstants.CENTER);
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Georgia", Font.BOLD, 26));
        header.add(lblTitle, BorderLayout.CENTER);

        JButton btnExit = new JButton("X");
        btnExit.setFont(new Font("Arial", Font.BOLD, 20));
        btnExit.setBackground(new Color(220, 20, 60));
        btnExit.setForeground(Color.WHITE);
        btnExit.addActionListener(e -> dispose());
        header.add(btnExit, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        // ---------- FORM PANEL ----------
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(new Color(245, 245, 245));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;

        // Leave Type
        gbc.gridx = 0;
        gbc.gridy = row;
        form.add(new JLabel("Leave Type:"), gbc);
        comboType = new JComboBox<>(new String[]{"Select Type", "Full Day", "Half Day"});
        gbc.gridx = 1;
        form.add(comboType, gbc);
        row++;

        // Reason
        gbc.gridx = 0; gbc.gridy = row;
        form.add(new JLabel("Reason:"), gbc);

        txtReason = new JTextField();
        gbc.gridx = 1;
        form.add(txtReason, gbc);
        row++;

        // Apply Date
        gbc.gridx = 0; gbc.gridy = row;
        form.add(new JLabel("Apply Date:"), gbc);

        spinnerApply = new JSpinner(new SpinnerDateModel());
        spinnerApply.setEditor(new JSpinner.DateEditor(spinnerApply, "yyyy-MM-dd"));
        gbc.gridx = 1;
        form.add(spinnerApply, gbc);
        row++;

        // Starting Date
        gbc.gridx = 0; gbc.gridy = row;
        form.add(new JLabel("Starting Date:"), gbc);

        spinnerStart = new JSpinner(new SpinnerDateModel());
        spinnerStart.setEditor(new JSpinner.DateEditor(spinnerStart, "yyyy-MM-dd"));
        gbc.gridx = 1;
        form.add(spinnerStart, gbc);
        row++;

        // Ending Date
        gbc.gridx = 0; gbc.gridy = row;
        form.add(new JLabel("Ending Date:"), gbc);

        spinnerEnd = new JSpinner(new SpinnerDateModel());
        spinnerEnd.setEditor(new JSpinner.DateEditor(spinnerEnd, "yyyy-MM-dd"));
        gbc.gridx = 1;
        form.add(spinnerEnd, gbc);
        row++;

        // Department
        gbc.gridx = 0; gbc.gridy = row;
        form.add(new JLabel("Department:"), gbc);

        comboDept = new JComboBox<>();
        deptMap = new HashMap<>();
        loadDepartments();

        gbc.gridx = 1;
        form.add(comboDept, gbc);
        row++;

        // Employee ID
        gbc.gridx = 0; gbc.gridy = row;
        form.add(new JLabel("Employee ID:"), gbc);

        txtEmp = new JTextField();
        gbc.gridx = 1;
        form.add(txtEmp, gbc);
        row++;

        // Buttons
        JButton btnSubmit = styledButton("Submit", new Color(60, 179, 113));
        JButton btnBack = styledButton("Back", new Color(220, 20, 60));

        JPanel btnPanel = new JPanel();
        btnPanel.add(btnSubmit);
        btnPanel.add(btnBack);

        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 2;
        form.add(btnPanel, gbc);

        add(form, BorderLayout.CENTER);

        // ---------- ACTIONS ----------
        btnBack.addActionListener(e -> dispose());                    // back to previous window
        btnSubmit.addActionListener(e -> submitLeave());              // move to submit button action 

        setVisible(true);
    }

    private JButton styledButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setPreferredSize(new Dimension(140, 40));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 16));
        return btn;
    }

    private void loadDepartments() {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT Dept_ID, Dept_Name FROM Department");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String id = rs.getString("Dept_ID");
                String name = rs.getString("Dept_Name");
                deptMap.put(name, id);
                comboDept.addItem(name);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading departments: " + e.getMessage());
        }
    }

    private void submitLeave() {
        try {
            String leaveType = comboType.getSelectedItem().toString();
            String reason = txtReason.getText().trim();
            String empID = txtEmp.getText().trim();
            String deptName = comboDept.getSelectedItem().toString();
            String deptID = deptMap.get(deptName);

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String applyDate = sdf.format((Date) spinnerApply.getValue());
            String startDate = sdf.format((Date) spinnerStart.getValue());
            String endDate = sdf.format((Date) spinnerEnd.getValue());

            if (leaveType.equals("Select Type") || reason.isEmpty() || empID.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields must be filled!");
                return;
            }

            try (Connection con = DBConnection.getConnection()) {

                PreparedStatement check = con.prepareStatement(
                        "SELECT Employee_ID FROM Employee WHERE Employee_ID=?"
                );
                check.setString(1, empID);
                ResultSet rs = check.executeQuery();

                if (!rs.next()) {
                    JOptionPane.showMessageDialog(this, "Employee ID does not exist!");
                    return;
                }

                String sql = "INSERT INTO Leave_Request " +
                        "(Leave_Type, Reason, Apply_Date, Leave_Starting_Date, Leave_Ending_Date, Employee_ID, Dept_ID) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?)";

                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, leaveType);
                ps.setString(2, reason);
                ps.setString(3, applyDate);
                ps.setString(4, startDate);
                ps.setString(5, endDate);
                ps.setString(6, empID);
                ps.setString(7, deptID);

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "Leave Request Submitted Successfully!");
                dispose();
                // new DashBoard("", "user");
            }
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}
