package Swing;

import DataBaseConnection.DBConnection;
import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class UserLeaveStatusForm extends JFrame {

    private DefaultTableModel model;
    private JTable table;
    private JTextField searchField;
    
    public UserLeaveStatusForm() {
        setTitle("Employee Leave Status");
        setSize(1280, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // ------------------ HEADER ------------------
        JPanel header = new JPanel(new BorderLayout());
        header.setPreferredSize(new Dimension(1280, 60));
        header.setBackground(new Color(30, 144, 255));

        // Title in center
        JLabel title = new JLabel("Employee Leave Status", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Georgia", Font.BOLD, 26));
        header.add(title, BorderLayout.CENTER);

        // Exit button on right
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

        // Search label & field
        JLabel lblSearch = new JLabel("Employee ID:");
        lblSearch.setBounds(50, 20, 120, 30);
        lblSearch.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(lblSearch);

        searchField = new JTextField();
        searchField.setBounds(180, 20, 300, 30);
        panel.add(searchField);

        // Search button
        JButton btnSearch = styledButton("Search", new Color(65, 105, 225));
        btnSearch.setBounds(500, 20, 120, 30);
        panel.add(btnSearch);
        btnSearch.addActionListener(e -> loadLeaveData(searchField.getText().trim()));

        // Table
        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{"Leave ID","Employee ID", "Leave Type", "Start Date", "End Date", "Reason", "Status"});
        table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Tahoma", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 16));
        table.getTableHeader().setBackground(new Color(210, 210, 210));

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(50, 70, 1100, 500);
        panel.add(scroll);

        // Back button
        JButton btnBack = styledButton("Back", new Color(220, 20, 60));
        btnBack.setBounds(580, 600, 120, 40);
        panel.add(btnBack);
        btnBack.addActionListener(e -> dispose());

        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    // ------------------ LOAD LEAVE DATA ------------------
    private void loadLeaveData(String empID) {
        if(empID.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter an Employee ID!");
            return;
        }

        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT Employee_ID, Leave_ID, Leave_Type, Leave_Starting_Date, Leave_Ending_Date, Reason, Status " +
                           "FROM Leave-Request, Leave_Status WHERE Employee_ID = ?";

            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, empID);
            ResultSet rs = pst.executeQuery();

            model.setRowCount(0); // clear previous data

            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                model.addRow(new Object[]{
                        rs.getInt("Leave_ID"),
                        rs.getInt("Employee_ID"),
                        rs.getString("Leave_Type"),
                        rs.getDate("Leave_Starting_Date"),
                        rs.getDate("Leave_Ending_Date"),
                        rs.getString("Reason"),
                        rs.getString("Status")
                });
            }

            if(!hasData) {
                JOptionPane.showMessageDialog(this, "No leave records found for Employee ID: " + empID);
            }

            rs.close();
            pst.close();
            con.close();
        } catch (SQLException e) {

            JOptionPane.showMessageDialog(this, "Error loading leave data: " + e.getMessage());
        }
    }

    // ---------- CUSTOM BUTTON STYLE ----------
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
