package Swing;

import DataBaseConnection.DBConnection;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.*;

public class DepartmentForm extends JFrame {

    public DepartmentForm() {
        
        setTitle("ELMS - Department Management");
        setSize(1280, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());

        // ---------------- HEADER ----------------
        JPanel header = new JPanel(new BorderLayout());
        header.setPreferredSize(new Dimension(1280, 60));
        header.setBackground(new Color(30, 144, 255));

        JLabel title = new JLabel("Add Department", SwingConstants.CENTER);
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

        JLabel lblName = new JLabel("Department Name:");
        lblName.setBounds(120, 100, 200, 30);
        panel.add(lblName);

        JTextField txtName = new JTextField();
        txtName.setBounds(300, 100, 300, 35);
        panel.add(txtName);

        JLabel lblTel = new JLabel("Telephone:");
        lblTel.setBounds(120, 160, 200, 30);
        panel.add(lblTel);

        JTextField txtTel = new JTextField();
        txtTel.setBounds(300, 160, 300, 35);
        panel.add(txtTel);

        JLabel lblHead = new JLabel("Department Head:");
        lblHead.setBounds(120, 220, 200, 30);
        panel.add(lblHead);

        JTextField txtHead = new JTextField();
        txtHead.setBounds(300, 220, 300, 35);
        panel.add(txtHead);

        // Buttons
        JButton btnSave = styledButton("Save", new Color(60, 179, 113));
        btnSave.setBounds(180, 300, 150, 40);
        panel.add(btnSave);

        JButton btnBack = styledButton("Back", new Color(220, 20, 60));
        btnBack.setBounds(350, 300, 150, 40);
        panel.add(btnBack);
        btnBack.addActionListener(e -> dispose());

        // Footer
        JLabel footer = new JLabel("© 2025 LeaveEase – All rights reserved.");
        footer.setBounds(0, 630, 600, 30);
        footer.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(footer);

        add(panel, BorderLayout.CENTER);

        // ---------------- SAVE LOGIC ----------------
        btnSave.addActionListener(e -> {

            String sql = "INSERT INTO Department (Dept_Name, Tel_No, Dept_Head) VALUES (?, ?, ?)";
            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, txtName.getText());
                ps.setString(2, txtTel.getText());
                ps.setString(3, txtHead.getText());

                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Department Added Successfully!");
                
                // Clear fields
                txtName.setText("");
                txtTel.setText("");
                txtHead.setText("");

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        setVisible(true);
    }

    // Styled button method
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
