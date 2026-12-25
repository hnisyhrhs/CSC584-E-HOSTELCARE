
package com.ehostelcare.dao;

import com.ehostelcare.connection.DBConnection;
import com.ehostelcare.model.Technician;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TechnicianDAO {

    // Login technician using email and password
    public Technician loginTechnician(String email, String password) {

        String sql = "SELECT * FROM TECHNICIAN "
                   + "WHERE techEmail = ? AND techPassword = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    Technician technician = new Technician();

                    technician.setTechID(rs.getInt("techID"));
                    technician.setTechName(rs.getString("techName"));
                    technician.setTechEmail(rs.getString("techEmail"));
                    technician.setTechPassword(rs.getString("techPassword"));
                    technician.setDepartID(rs.getInt("departID"));

                    return technician;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}
