package Swing;

import DataBaseConnection.DBConnection;
import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class EmployeeSearchForm extends JFrame {

    JTable table;
    DefaultTableModel model;
    JTextField searchField;

    public EmployeeSearchForm() {

        setTitle("Employee Search");
        setSize(1280, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // ------------------ HEADER ------------------
        JPanel header = new JPanel(new BorderLayout());
        header.setPreferredSize(new Dimension(1280, 60));
        header.setBackground(new Color(30, 144, 255));

        JLabel title = new JLabel("Employee Search", SwingConstants.CENTER);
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

        // ------------------ MAIN PANEL ------------------
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(245, 245, 245));

        // Search label and field
        JLabel lblSearch = new JLabel("Employee ID:");
        lblSearch.setBounds(50, 20, 120, 30);
        lblSearch.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(lblSearch);

        searchField = new JTextField();
        searchField.setBounds(180, 20, 300, 30);
        panel.add(searchField);

        JButton searchBtn = styledButton("Search", new Color(65, 105, 225));
        searchBtn.setBounds(500, 20, 120, 30);
        panel.add(searchBtn);

        // Table
        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{"Employee ID", "Name", "Department ID", "Email", "Phone"});
        table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Tahoma", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 16));
        table.getTableHeader().setBackground(new Color(210, 210, 210));

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(50, 70, 600, 400);
        panel.add(scroll);

        // Back button
        JButton btnBack = styledButton("Back", new Color(220, 20, 60));
        btnBack.setBounds(300, 500, 120, 40);
        panel.add(btnBack);
        btnBack.addActionListener(e -> dispose());

        // Search button action
        searchBtn.addActionListener(e -> searchEmployeeByID());

        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    // ---------- SEARCH BY EMPLOYEE_ID ----------
    private void searchEmployeeByID() {
        String empID = searchField.getText().trim();
        model.setRowCount(0); // clear table

        if(empID.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter an Employee ID!");
            return;
        }

        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT Employee_ID, First_Name, Last_Name, Dept_ID, Email, Tel_No FROM Employee WHERE Employee_ID = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, empID);
            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                model.addRow(new Object[]{
                        rs.getString("Employee_ID"),
                        rs.getString("First_Name") + " " + rs.getString("Last_Name"),
                        rs.getString("Dept_ID"),
                        rs.getString("Email"),
                        rs.getString("Tel_No")
                });
            } else {
                JOptionPane.showMessageDialog(this, "No employee found with ID: " + empID);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    // ---------- CUSTOM BUTTON ----------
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
