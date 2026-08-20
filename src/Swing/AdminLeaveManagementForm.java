package Swing;

import DataBaseConnection.DBConnection;
import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;


public class AdminLeaveManagementForm extends JFrame {


    private JTable table;
    private DefaultTableModel model;

    public AdminLeaveManagementForm(String role) {

        // ---------- ADMIN ACCESS CHECK ----------
        if (!role.equalsIgnoreCase("admin")) {
            JOptionPane.showMessageDialog(null,
                    "Access Denied! Only admins can manage leave requests.",
                    "ACCESS DENIED",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        //Title
        setTitle("ELMS - Manage Leave Requests");
        setSize(1280, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);

        // ---------- HEADER ----------
        JPanel header = new JPanel(new BorderLayout());
        header.setPreferredSize(new Dimension(1280, 60));
        header.setBackground(new Color(30, 144, 255));

        JLabel title = new JLabel("Manage Leave Requests", SwingConstants.CENTER);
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

        // ---------- TABLE ----------
        String[] columns = {"Leave ID", "Employee", "Leave Type", "Reason",
                "Apply Date", "Start Date", "End Date", "Status", "Employee_ID"};
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // prevent editing
            }
        };

        table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 16));
        table.getTableHeader().setBackground(new Color(210, 210, 210));
        table.setDefaultRenderer(Object.class, new StatusRenderer());

        // Hide Employee_ID column (used internally)
        table.removeColumn(table.getColumnModel().getColumn(8));

        JScrollPane scroll = new JScrollPane(table);
        add(scroll, BorderLayout.CENTER);

        // ---------- BUTTON PANEL ----------
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(240, 248, 255));

        JButton btnApprove = styledButton("Approve", new Color(60, 179, 113));
        JButton btnReject = styledButton("Reject", new Color(255, 140, 0));
        JButton btnDelete = styledButton("Delete Request", new Color(220, 20, 60));
        JButton btnRefresh = styledButton("Refresh", new Color(65, 105, 225));

        buttonPanel.add(btnApprove);
        buttonPanel.add(btnReject);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnRefresh);

        add(buttonPanel, BorderLayout.SOUTH);

        // ---------- LOAD DATA ----------
        loadLeaveRequests();

        // ---------- ALL BUTTON ACTIONS ----------
        btnApprove.addActionListener(e -> updateStatus("Approved"));
        btnReject.addActionListener(e -> updateStatus("Rejected"));
        btnDelete.addActionListener(e -> deleteRequest());
        btnRefresh.addActionListener(e -> loadLeaveRequests());

        setVisible(true);
    }

    // ---------- CUSTOM BUTTON ----------
    private JButton styledButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 16));
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setPreferredSize(new Dimension(180, 45));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    // ---------- LOAD LEAVE REQUESTS ----------
    private void loadLeaveRequests() {
        model.setRowCount(0); // clear previous data

        String sql = """
                SELECT 
                    L.Leave_ID,
                    CONCAT(E.First_Name, ' ', E.Last_Name) AS EmpName,
                    L.Leave_Type,
                    L.Reason,
                    L.Apply_Date,
                    L.Leave_Starting_Date,
                    L.Leave_Ending_Date,
                    COALESCE(S.Status_Approval, 'Pending') AS Status,
                    E.Employee_ID
                FROM Leave_Request L
                JOIN Employee E ON L.Employee_ID = E.Employee_ID
                LEFT JOIN Leave_Status S ON L.Leave_ID = S.Leave_ID AND E.Employee_ID = S.Employee_ID
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                model.addRow(new Object[]{

                        rs.getInt("Leave_ID"),
                        rs.getString("EmpName"),
                        rs.getString("Leave_Type"),
                        rs.getString("Reason"),
                        rs.getDate("Apply_Date"),
                        rs.getDate("Leave_Starting_Date"),
                        rs.getDate("Leave_Ending_Date"),
                        rs.getString("Status"),
                        rs.getInt("Employee_ID")

                });
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading data: " + ex.getMessage());
        }
    }

    // ---------- UPDATE STATUS ----------
    private void updateStatus(String newStatus) {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a request first!");
            return;
        }

        int leaveID = Integer.parseInt(model.getValueAt(row, 0).toString());
        int employeeID = Integer.parseInt(model.getValueAt(row, 8).toString());

        // Insert into Leave_Status if not exists
        String sqlCheck = "SELECT * FROM Leave_Status WHERE Leave_ID=? AND Employee_ID=?";
        String sqlInsert = "INSERT INTO Leave_Status(Leave_ID, Employee_ID, Status_Approval) VALUES(?,?,?)";
        String sqlUpdate = "UPDATE Leave_Status SET Status_Approval=? WHERE Leave_ID=? AND Employee_ID=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement psCheck = con.prepareStatement(sqlCheck)) {

            psCheck.setInt(1, leaveID);
            psCheck.setInt(2, employeeID);
            ResultSet rs = psCheck.executeQuery();

            if (rs.next()) {
                // update existing
                try (PreparedStatement psUpdate = con.prepareStatement(sqlUpdate)) {
                    psUpdate.setString(1, newStatus);
                    psUpdate.setInt(2, leaveID);
                    psUpdate.setInt(3, employeeID);
                    psUpdate.executeUpdate();
                }
            } else {
                // insert new
                try (PreparedStatement psInsert = con.prepareStatement(sqlInsert)) {
                    psInsert.setInt(1, leaveID);
                    psInsert.setInt(2, employeeID);
                    psInsert.setString(3, newStatus);
                    psInsert.executeUpdate();
                }
            }

            model.setValueAt(newStatus, row, 7); // update table
            JOptionPane.showMessageDialog(this, "Leave request " + newStatus + " successfully!");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error updating status: " + ex.getMessage());
        }
    }

    // ---------- DELETE REQUEST ----------
    private void deleteRequest() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a request first!");
            return;
        }

        int leaveID = Integer.parseInt(model.getValueAt(row, 0).toString());
        int employeeID = Integer.parseInt(model.getValueAt(row, 8).toString());

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure to delete this leave request?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) return;

        String sql1 = "DELETE FROM Leave_Status WHERE Leave_ID=? AND Employee_ID=?";
        String sql2 = "DELETE FROM Leave_Request WHERE Leave_ID=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps1 = con.prepareStatement(sql1);
             PreparedStatement ps2 = con.prepareStatement(sql2)) {

            ps1.setInt(1, leaveID);
            ps1.setInt(2, employeeID);
            ps1.executeUpdate();

            ps2.setInt(1, leaveID);
            ps2.executeUpdate();

            model.removeRow(row);
            JOptionPane.showMessageDialog(this, "Leave request deleted!");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error deleting request: " + ex.getMessage());
        }
    }



    // ---------- STATUS RENDERER ----------
    private class StatusRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {

            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

            if (value != null && column == 7) {
                String status = value.toString();
                switch (status) {
                    case "Approved" -> c.setForeground(new Color(0, 128, 0));
                    case "Rejected" -> c.setForeground(Color.RED);
                    default -> c.setForeground(new Color(255, 140, 0));
                }

            } else {
                c.setForeground(Color.BLACK);
            }

            return c;
        }
    }
}