package Swing;

import java.awt.*;
import javax.swing.*;


public class DashBoard extends JFrame {

    public DashBoard(String username, String role) {

        setTitle("ELMS - Dashboard");
        setSize(1280, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());

        // ------------------ HEADER BAR ------------------
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setPreferredSize(new Dimension(1280, 70));
        headerPanel.setBackground(new Color(30, 144, 255));

        //------------ Welcome message and role display with username ---------------
        JLabel lblUser = new JLabel("Hi, " + username + " (" + role + ")");
        lblUser.setFont(new Font("Georgia", Font.BOLD, 18));
        lblUser.setForeground(Color.WHITE);
        lblUser.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));
        headerPanel.add(lblUser, BorderLayout.WEST);

        //----------- Dashboard title in center -------------
        JLabel lblTitle = new JLabel("Dashboard", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Georgia", Font.BOLD, 30));
        lblTitle.setForeground(Color.WHITE);
        headerPanel.add(lblTitle, BorderLayout.CENTER);

        // ------------Logout button on right--------------
        JButton btnLogout = new JButton("Logout");
        btnLogout.setPreferredSize(new Dimension(120, 50));
        btnLogout.setBackground(new Color(220, 20, 60));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setFont(new Font("Arial", Font.BOLD, 16));
        
        // when click logout btn 
        btnLogout.addActionListener(e -> {
            dispose();
            new LoginForm();
        });

        headerPanel.add(btnLogout, BorderLayout.EAST);
        add(headerPanel, BorderLayout.NORTH);


        // ------------------ BACKGROUND MAIN PANEL. it will be calling from backgroundPanel.java file 
        BackgroundPanel mainPanel = new BackgroundPanel("C:\\Users\\Hp\\OneDrive\\Pictures\\features-of-employee-management-system.png");
        mainPanel.setLayout(new GridBagLayout());
        add(mainPanel, BorderLayout.CENTER);

        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(20, 20, 20, 20);

        int row = 0;

        // ---------------- ADMIN BUTTONS ----------------
        if (role.equalsIgnoreCase("admin")) {
            addButton(mainPanel, gc, row++, "Manage Employees", e -> new EmployeeForm());
            addButton(mainPanel, gc, row++, "Manage Departments", e -> new DepartmentForm());
            addButton(mainPanel, gc, row++, "Search Employees", e -> new EmployeeSearchForm());
            addButton(mainPanel, gc, row++, "View Employees", e -> new EmployeeViewForm());
            addButton(mainPanel, gc, row++, "LeaveApprove/Reject", e -> new AdminLeaveManagementForm(role));
            addButton(mainPanel, gc, row++, "Employee Registration", e -> new RegisterForm());
        }

        // ---------------- USER / ADMIN COMMON ----------------
        addButton(mainPanel, gc, row++, "Apply For Leave", e -> new LeaveRequestForm());

        if (role.equalsIgnoreCase("user")) {
            // String empID="?"; // Logged-in employee ID

            addButton(mainPanel, gc, row++, "My Leave Status", e -> new UserLeaveStatusForm());
        }

        // ------------------ FOOTER ------------------
        JLabel footer = new JLabel("© 2025 LeaveEase – All rights reserved.", SwingConstants.CENTER);
        footer.setPreferredSize(new Dimension(1280, 40));
        footer.setFont(new Font("Arial", Font.PLAIN, 14));
        add(footer, BorderLayout.SOUTH);

        setVisible(true);
    }

    // BUTTON STYLE
    private void addButton(JPanel panel, GridBagConstraints gc, int row, String text, java.awt.event.ActionListener action) {
        JButton btn = new JButton(text);
        btn.setPreferredSize(new Dimension(350, 50));
        btn.setFont(new Font("Arial", Font.BOLD, 16));
        btn.setBackground(new Color(65, 105, 225));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.addActionListener(action);

        gc.gridx = 0;
        gc.gridy = row;

        panel.add(btn, gc);
    }
}
