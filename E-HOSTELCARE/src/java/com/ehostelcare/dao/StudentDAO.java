
package com.ehostelcare.dao;

import com.ehostelcare.connection.DBConnection;
import com.ehostelcare.model.Student;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDAO {

    // Register new student
    public boolean registerStudent(Student student) {

        String sql = "INSERT INTO STUDENT "
                   + "(studID, studName, studEmail, studPassword) "
                   + "VALUES (NEXT VALUE FOR STUDID_SEQ, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, student.getStudName());
            ps.setString(2, student.getStudEmail());
            ps.setString(3, student.getStudPassword());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Login student using email and password
    public Student loginStudent(String email, String password) {

        String sql = "SELECT * FROM STUDENT "
                   + "WHERE studEmail = ? AND studPassword = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Student student = new Student();

                    student.setStudID(rs.getInt("studID"));
                    student.setStudName(rs.getString("studName"));
                    student.setStudEmail(rs.getString("studEmail"));
                    student.setStudPassword(rs.getString("studPassword"));

                    return student;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Check whether student email already exists
    public boolean isEmailExists(String email) {

        String sql = "SELECT studID FROM STUDENT "
                   + "WHERE studEmail = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}
