package Swing;

import DataBaseConnection.DBConnection;
import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class RegisterForm extends JFrame {

    public RegisterForm() {

        setTitle("Register - Employee Leave Management System");
        setSize(1280, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        // ---------- BACKGROUND IMAGE PANEL ----------
        BackgroundPanel bgPanel = new BackgroundPanel("C:\\Users\\Hp\\OneDrive\\Pictures\\ELS.jpg");
        bgPanel.setBounds(0, 0, 1280, 800);
        bgPanel.setLayout(null);
        add(bgPanel);

        // ---------- TITLE ----------
        JLabel title = new JLabel("Create New Account");
        title.setBounds(0, 40, 1280, 50);
        title.setFont(new Font("Georgia", Font.BOLD, 32));
        title.setForeground(Color.WHITE);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        bgPanel.add(title);

        // ---------- FORM PANEL (simple rectangle, transparent) ----------
        JPanel formBox = new JPanel(null);
        formBox.setBounds(400, 150, 480, 360);
        formBox.setBackground(new Color(0, 0, 0, 160)); // Transparent dark panel
        bgPanel.add(formBox);

        // ---------- LABELS ----------
        JLabel userLbl = new JLabel("Username:");
        userLbl.setBounds(50, 40, 150, 30);
        userLbl.setFont(new Font("Arial", Font.BOLD, 16));
        userLbl.setForeground(Color.WHITE);
        formBox.add(userLbl);

        JTextField userField = new JTextField();
        userField.setBounds(180, 40, 220, 30);
        formBox.add(userField);

        JLabel passLbl = new JLabel("Password:");
        passLbl.setBounds(50, 100, 150, 30);
        passLbl.setFont(new Font("Arial", Font.BOLD, 16));
        passLbl.setForeground(Color.WHITE);
        formBox.add(passLbl);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(180, 100, 220, 30);
        formBox.add(passField);

        JLabel roleLbl = new JLabel("Role:");
        roleLbl.setBounds(50, 160, 150, 30);
        roleLbl.setFont(new Font("Arial", Font.BOLD, 16));
        roleLbl.setForeground(Color.WHITE);
        formBox.add(roleLbl);

        JComboBox<String> roleField = new JComboBox<>(new String[]{"Select Role", "admin", "user"});
        roleField.setBounds(180, 160, 220, 30);
        formBox.add(roleField);

        // ---------- REGISTER BUTTON ----------
        JButton registerBtn = new JButton("Register");
        registerBtn.setBounds(70, 230, 150, 45);
        registerBtn.setFont(new Font("Arial", Font.BOLD, 17));
        registerBtn.setBackground(new Color(0, 150, 255));
        registerBtn.setForeground(Color.WHITE);
        registerBtn.setFocusPainted(false);
        formBox.add(registerBtn);

        // ---------- CANCEL BUTTON ----------
        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.setBounds(250, 230, 150, 45);
        cancelBtn.setFont(new Font("Arial", Font.BOLD, 17));
        cancelBtn.setBackground(new Color(255, 70, 70));
        cancelBtn.setForeground(Color.WHITE);
        cancelBtn.setFocusPainted(false);
        cancelBtn.addActionListener(e -> dispose());
        formBox.add(cancelBtn);

        // ---------- FOOTER ----------
        JLabel footer = new JLabel("© 2025 LeaveEase – All rights reserved.");
        footer.setBounds(0, 720, 1280, 40);
        footer.setForeground(Color.WHITE);
        footer.setHorizontalAlignment(SwingConstants.CENTER);
        bgPanel.add(footer);

        // ---------- DB INSERT ----------
        registerBtn.addActionListener(e -> {

            String username = userField.getText().trim();
            String password = new String(passField.getPassword()).trim();
            String role = roleField.getSelectedItem().toString();

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields are required!");
                return;
            }

            if (role.equals("Select Role")) {
                JOptionPane.showMessageDialog(this, "Please select a role!");
                return;
            }

            try {
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO admin(username, password, role) VALUES(?, ?, ?)"
                );

                ps.setString(1, username);
                ps.setString(2, password);
                ps.setString(3, role);
                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "User Registered Successfully!");

                dispose();
                // new LoginForm();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
                ex.printStackTrace();
            }
        });

        setVisible(true);
    }
}
