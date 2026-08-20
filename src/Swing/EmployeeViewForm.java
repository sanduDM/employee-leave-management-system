package Swing;

import DataBaseConnection.DBConnection;
import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class EmployeeViewForm extends JFrame {

    JTable table;
    DefaultTableModel model;

    public EmployeeViewForm() {

        setTitle("Employee Details");
        setSize(1280, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // ------------------ HEADER PANEL ------------------
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setPreferredSize(new Dimension(1280, 60));
        headerPanel.setBackground(new Color(30, 144, 255));

        JLabel title = new JLabel("Employee Details", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Georgia", Font.BOLD, 26));
        headerPanel.add(title, BorderLayout.CENTER);

        JButton btnExit = new JButton("X");
        btnExit.setPreferredSize(new Dimension(60, 60));
        btnExit.setFont(new Font("Arial", Font.BOLD, 20));
        btnExit.setBackground(new Color(220, 20, 60));
        btnExit.setForeground(Color.WHITE);
        btnExit.setFocusPainted(false);
        btnExit.setBorder(BorderFactory.createEmptyBorder());
        btnExit.addActionListener(e -> dispose());
        headerPanel.add(btnExit, BorderLayout.EAST);

        add(headerPanel, BorderLayout.NORTH);

        // ------------------ TABLE ------------------
        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{
            "Employee ID", "First Name", "Last Name", "Email", "Tel No", "Join Date", "Department"
        });

        table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Tahoma", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 16));
        table.getTableHeader().setBackground(new Color(210, 210, 210));

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(scroll, BorderLayout.CENTER);

        loadEmployees();  // Load all employees

        // ------------------ BUTTON PANEL ------------------
        JPanel btnPanel = new JPanel();
        btnPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 15));
        btnPanel.setBackground(new Color(245, 245, 245));

        JButton btnEdit = styledButton("Edit", new Color(60, 179, 113));
        JButton btnDelete = styledButton("Delete", new Color(220, 20, 60));
        JButton btnRefresh = styledButton("Refresh", new Color(65, 105, 225));

        btnPanel.add(btnEdit);
        btnPanel.add(btnDelete);
        btnPanel.add(btnRefresh);

        add(btnPanel, BorderLayout.SOUTH);

        // ------------------ BUTTON ACTIONS ------------------

        // EDIT
        btnEdit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select an employee to edit");
                return;
            }
            int empId = Integer.parseInt(model.getValueAt(row, 0).toString());
            new EmployeeEditForm(empId); // Open edit form
        });

        // DELETE
        btnDelete.addActionListener(e -> deleteEmployee());

        // REFRESH
        btnRefresh.addActionListener(e -> refreshTable());

        setVisible(true);
    }

    // ---------- Custom Styled Button ----------
    private JButton styledButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setPreferredSize(new Dimension(130, 40));
        btn.setFont(new Font("Arial", Font.BOLD, 15));
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder());
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    // ---------- LOAD EMPLOYEES ----------
private void loadEmployees() {
    try {
        Connection con = DBConnection.getConnection();
        String sql = """
            SELECT e.Employee_ID, e.First_Name, e.Last_Name,
                   e.Email, e.Tel_No, e.Join_Date, d.Dept_Name
            FROM Employee e
            INNER JOIN Department d ON e.Dept_ID = d.Dept_ID
        """;

        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        model.setRowCount(0);

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("Employee_ID"),
                rs.getString("First_Name"),
                rs.getString("Last_Name"),
                rs.getString("Email"),
                rs.getString("Tel_No"),
                rs.getString("Join_Date"),
                rs.getString("Dept_Name")
            });
        }

        con.close();

    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error loading employees: " + ex.getMessage());
    }
}


    // ---------- DELETE ----------
    private void deleteEmployee() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select an employee to delete");
            return;
        }

        int empId = Integer.parseInt(model.getValueAt(row, 0).toString());
        int confirm = JOptionPane.showConfirmDialog(
            this, "Are you sure you want to delete?", "Confirm", JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                Connection con = DBConnection.getConnection();
                String sql = "DELETE FROM Employee WHERE Employee_ID = ?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setInt(1, empId);
                ps.executeUpdate();
                con.close();

                JOptionPane.showMessageDialog(this, "Employee Deleted!");
                refreshTable();

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    // ---------- REFRESH ----------
    private void refreshTable() {
        loadEmployees();
        model.fireTableDataChanged();
    }
}
