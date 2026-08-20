package Swing;

import DataBaseConnection.DBConnection;
import java.awt.*;
import java.io.File;
import java.sql.*;
import javax.swing.*;

public class LoginForm extends JFrame {

    public LoginForm() {
        setTitle("Employee Leave Management System");
        setSize(1280, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        initUI();
        setVisible(true);
    }

    private void initUI() {
        // ---------- BACKGROUND IMAGE PANEL ----------
        BackgroundPanel bgPanel = new BackgroundPanel("C:\\Users\\Hp\\OneDrive\\Pictures\\ELMS.png");
        bgPanel.setBounds(0, 0, 1280, 800);
        bgPanel.setLayout(null);
        add(bgPanel);

        // ---------- TITLE ----------
        JLabel title = new JLabel("Employee Leave Management System");
        title.setBounds(0, 30, 1280, 50);
        title.setFont(new Font("Georgia", Font.BOLD, 32));
        title.setForeground(new Color(135, 206, 250)); // Light Sky Blue
        title.setHorizontalAlignment(SwingConstants.CENTER);
        bgPanel.add(title);
         
        JLabel tagline = new JLabel("Manage Leaves, Empower Teams");
        tagline.setBounds(0, 90, 1280, 30);
        tagline.setFont(new Font("Arial", Font.ITALIC, 20));
        tagline.setForeground(new Color(135, 206, 250)); // Light Sky Blue
        tagline.setHorizontalAlignment(SwingConstants.CENTER);
        bgPanel.add(tagline);


        // ---------- FORM PANEL (transparent dark) ----------  background behind login 
        JPanel formBox = new JPanel(null);
        formBox.setBounds(400, 180, 480, 400);
        formBox.setBackground(new Color(0, 0, 0, 160)); // semi-transparent
        bgPanel.add(formBox);

        // ---------- ELMS LOGO ----------
        JLabel logoLabel = new JLabel();
        logoLabel.setBounds(190, 10, 100, 100); // adjust position & size
        try {
            File logoFile = new File("C:\\Users\\Hp\\OneDrive\\Pictures\\login.png");
            if (logoFile.exists()) {
                Image img = new ImageIcon(logoFile.getAbsolutePath()).getImage();
                logoLabel.setIcon(new ImageIcon(img.getScaledInstance(100, 100, Image.SCALE_SMOOTH)));
            }
        } catch (Exception ex) {
            logoLabel.setText("Logo");
            logoLabel.setForeground(Color.WHITE);
            logoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        }
        formBox.add(logoLabel);

        // ---------- USERNAME ----------
        JLabel userLbl = new JLabel("Username:");
        userLbl.setBounds(50, 130, 150, 30);
        userLbl.setFont(new Font("Arial", Font.BOLD, 16));
        userLbl.setForeground(Color.WHITE);
        formBox.add(userLbl);

        JTextField userField = new JTextField();
        userField.setBounds(180, 130, 250, 30);
        userField.setBackground(new Color(60, 63, 65));
        userField.setForeground(Color.WHITE);
        userField.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        formBox.add(userField);

        // ---------- PASSWORD ----------
        JLabel passLbl = new JLabel("Password:");
        passLbl.setBounds(50, 180, 150, 30);
        passLbl.setFont(new Font("Arial", Font.BOLD, 16));
        passLbl.setForeground(Color.WHITE);
        formBox.add(passLbl);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(180, 180, 250, 30);
        passField.setBackground(new Color(60, 63, 65));
        passField.setForeground(Color.WHITE);
        passField.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        formBox.add(passField);

        // ---------- LOGIN BUTTON ----------
        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(90, 250, 140, 45);
        loginBtn.setFont(new Font("Arial", Font.BOLD, 18));
        loginBtn.setBackground(new Color(0, 150, 255));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        formBox.add(loginBtn);

        // ---------- CANCEL BUTTON ----------
        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.setBounds(250, 250, 140, 45);
        cancelBtn.setFont(new Font("Arial", Font.BOLD, 18));
        cancelBtn.setBackground(new Color(255, 70, 70));
        cancelBtn.setForeground(Color.WHITE);
        cancelBtn.setFocusPainted(false);
        cancelBtn.addActionListener(e -> dispose());
        formBox.add(cancelBtn);

        // ---------- FOOTER ----------
        JLabel footer = new JLabel("© 2025 LeaveEase – All rights reserved.");
        footer.setBounds(0, 730, 1280, 40);
        footer.setForeground(Color.WHITE);
        footer.setHorizontalAlignment(SwingConstants.CENTER);
        bgPanel.add(footer);

        // ---------- LOGIN LOGIC ----------
        loginBtn.addActionListener(e -> {
            String username = userField.getText().trim();
            String password = new String(passField.getPassword()).trim();

            // Validate inputs
            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter both Username and Password!");
                return;
            }

            try {
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(
                        "SELECT role FROM admin WHERE username=? AND password=?"
                );
                ps.setString(1, username);
                ps.setString(2, password);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    String role = rs.getString("role");
                    JOptionPane.showMessageDialog(this, "Login Successful! Welcome " + role + " " + username);
                    dispose();
                    new DashBoard(username, role);
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Username or Password!");
                }

                con.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
    }
}
