
package com.ehostelcare.dao;

import com.ehostelcare.connection.DBConnection;
import com.ehostelcare.model.Complaint;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ComplaintDAO {

    // Submit a new complaint
    
public boolean addComplaint(Complaint complaint) {

    String sql = "INSERT INTO COMPLAINT "
               + "(complaintID, studID, catID, techID, adminID, "
               + "block, roomNumber, description, startTime, endTime, "
               + "complaintStatus, complaintImage) "
               + "VALUES (NEXT VALUE FOR COMPLAINTID_SEQ, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, complaint.getStudID());
        ps.setInt(2, complaint.getCatID());

        if (complaint.getTechID() == null) {
            ps.setNull(3, java.sql.Types.INTEGER);
        } else {
            ps.setInt(3, complaint.getTechID());
        }

        if (complaint.getAdminID() == null) {
            ps.setNull(4, java.sql.Types.INTEGER);
        } else {
            ps.setInt(4, complaint.getAdminID());
        }

        ps.setString(5, complaint.getBlock());
        ps.setString(6, complaint.getRoomNumber());
        ps.setString(7, complaint.getDescription());

        ps.setTimestamp(8, complaint.getStartTime());
        ps.setTimestamp(9, complaint.getEndTime());

        ps.setString(10, complaint.getComplaintStatus());
        ps.setString(11, complaint.getComplaintImage());

        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

    // Get complaints submitted by a particular student
    public List<Complaint> getComplaintsByStudent(int studID) {

        List<Complaint> complaints = new ArrayList<>();

        String sql = "SELECT * FROM COMPLAINT WHERE studID = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studID);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    Complaint complaint = new Complaint();

                    complaint.setComplaintID(rs.getInt("complaintID"));
                    complaint.setStudID(rs.getInt("studID"));
                    complaint.setCatID(rs.getInt("catID"));
                    complaint.setTechID(rs.getInt("techID"));
                    complaint.setAdminID(rs.getInt("adminID"));
                    complaint.setBlock(rs.getString("block"));
                    complaint.setRoomNumber(rs.getString("roomNumber"));
                    complaint.setDescription(rs.getString("description"));
                    complaint.setStartTime(rs.getTimestamp("startTime"));
                    complaint.setEndTime(rs.getTimestamp("endTime"));
                    complaint.setComplaintStatus(rs.getString("complaintStatus"));
                    complaint.setComplaintImage(rs.getString("complaintImage"));

                    complaints.add(complaint);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return complaints;
    }

    // Get all complaints
    public List<Complaint> getAllComplaints() {

        List<Complaint> complaints = new ArrayList<>();

        String sql = "SELECT * FROM COMPLAINT";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Complaint complaint = new Complaint();

                complaint.setComplaintID(rs.getInt("complaintID"));
                complaint.setStudID(rs.getInt("studID"));
                complaint.setCatID(rs.getInt("catID"));
                complaint.setTechID(rs.getInt("techID"));
                complaint.setAdminID(rs.getInt("adminID"));
                complaint.setBlock(rs.getString("block"));
                complaint.setRoomNumber(rs.getString("roomNumber"));
                complaint.setDescription(rs.getString("description"));
                complaint.setStartTime(rs.getTimestamp("startTime"));
                complaint.setEndTime(rs.getTimestamp("endTime"));
                complaint.setComplaintStatus(rs.getString("complaintStatus"));
                complaint.setComplaintImage(rs.getString("complaintImage"));

                complaints.add(complaint);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return complaints;
    }

    // Update complaint status and end time
    public boolean updateComplaintStatus(
            int complaintID,
            String status,
            java.sql.Timestamp endTime) {

        String sql = "UPDATE COMPLAINT "
                   + "SET complaintStatus = ?, endTime = ? "
                   + "WHERE complaintID = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setTimestamp(2, endTime);
            ps.setInt(3, complaintID);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
