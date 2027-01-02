package com.ehostelcare.dao;

import com.ehostelcare.connection.DBConnection;
import com.ehostelcare.model.Ticket;
import java.sql.*;
import java.util.*;

// DAO (sebahagian Model): semua SQL tiket admin ada kat sini.
public class TicketDAO {

    // READ: ambil tiket, JOIN table lain untuk dapat nama. Filter ditambah kalau dipilih.
    public List<Ticket> getTickets(String status, String category, String block) throws SQLException {
        String sql = "SELECT c.complaintID, c.techID, cc.departID, s.studName, cc.catName, cc.defaultPriority, "
                + "d.departName, c.block, c.roomNumber, c.description, t.techName, c.complaintStatus "
                + "FROM COMPLAINT c "
                + "JOIN STUDENT s ON c.studID = s.studID "
                + "JOIN COMPLAINTCATEGORY cc ON c.catID = cc.catID "
                + "JOIN DEPARTMENT d ON cc.departID = d.departID "
                + "LEFT JOIN TECHNICIAN t ON c.techID = t.techID WHERE 1=1";
        List<String> params = new ArrayList<>();
        if (!status.isEmpty()) { sql += " AND c.complaintStatus = ?"; params.add(status); }
        if (!category.isEmpty()) { sql += " AND cc.catName = ?"; params.add(category); }
        if (!block.isEmpty()) { sql += " AND c.block = ?"; params.add(block); }
        sql += " ORDER BY c.complaintID DESC";

        List<Ticket> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // PreparedStatement: isi tanda ? satu-satu, elak SQL injection.
            for (int i = 0; i < params.size(); i++) ps.setString(i + 1, params.get(i));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Ticket v = new Ticket();
                    v.setComplaintID(rs.getInt("complaintID"));
                    v.setTechID(rs.getInt("techID"));
                    v.setDepartID(rs.getInt("departID"));
                    v.setStudent(rs.getString("studName"));
                    v.setCategory(rs.getString("catName"));
                    v.setPriority(rs.getString("defaultPriority"));
                    v.setDepartment(rs.getString("departName"));
                    v.setLocation(rs.getString("block") + " / " + rs.getString("roomNumber"));
                    v.setDescription(rs.getString("description"));
                    v.setTechnician(rs.getString("techName"));
                    v.setStatus(rs.getString("complaintStatus"));
                    list.add(v);
                }
            }
        }
        return list;
    }

    // DELETE: buang tiket ikut complaintID.
    public void delete(int id) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("DELETE FROM COMPLAINT WHERE complaintID = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    /** Each row is returned as a String array, one item per column. */
    private List<String[]> rows(String sql) throws SQLException {
        List<String[]> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            int n = rs.getMetaData().getColumnCount();
            while (rs.next()) {
                String[] r = new String[n];
                for (int i = 0; i < n; i++) r[i] = rs.getString(i + 1);
                list.add(r);
            }
        }
        return list;
    }

    // Purata jam dari startTime ke endTime (function Derby).
    private static final String HOURS = "AVG(CAST({fn TIMESTAMPDIFF(SQL_TSI_HOUR, c.startTime, c.endTime)} AS DOUBLE))";

    // Query untuk dashboard: COUNT dan AVG dengan GROUP BY.
    public List<String[]> countByStatus() throws SQLException {
        return rows("SELECT complaintStatus, COUNT(*) FROM COMPLAINT GROUP BY complaintStatus");
    }

    public List<String[]> countByCategory() throws SQLException {
        return rows("SELECT cc.catName, COUNT(c.complaintID) FROM COMPLAINTCATEGORY cc "
                + "LEFT JOIN COMPLAINT c ON cc.catID = c.catID GROUP BY cc.catName");
    }

    public List<String[]> hoursByBlock() throws SQLException {
        return rows("SELECT c.block, " + HOURS + " FROM COMPLAINT c "
                + "WHERE c.complaintStatus = 'Resolved' GROUP BY c.block");
    }

    public List<String[]> technicianPerformance() throws SQLException {
        return rows("SELECT t.techName, COUNT(*), " + HOURS + " FROM COMPLAINT c "
                + "JOIN TECHNICIAN t ON c.techID = t.techID "
                + "WHERE c.complaintStatus = 'Resolved' GROUP BY t.techID, t.techName");
    }
}
