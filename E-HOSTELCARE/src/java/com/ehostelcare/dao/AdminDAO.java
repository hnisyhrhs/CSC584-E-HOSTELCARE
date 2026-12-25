
package com.ehostelcare.dao;

import com.ehostelcare.connection.DBConnection;
import com.ehostelcare.model.Admin;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminDAO {

    // Login admin using email and password
    public Admin loginAdmin(String email, String password) {

        String sql = "SELECT * FROM ADMIN "
                   + "WHERE adminEmail = ? AND adminPassword = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    Admin admin = new Admin();

                    admin.setAdminID(rs.getInt("adminID"));
                    admin.setAdminName(rs.getString("adminName"));
                    admin.setAdminEmail(rs.getString("adminEmail"));
                    admin.setAdminPassword(rs.getString("adminPassword"));

                    return admin;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}
