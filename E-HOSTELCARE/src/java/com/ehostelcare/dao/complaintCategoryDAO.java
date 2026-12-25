
package com.ehostelcare.dao;

import com.ehostelcare.connection.DBConnection;
import com.ehostelcare.model.ComplaintCategory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class complaintCategoryDAO {

    // Get all complaint categories
    public List<ComplaintCategory> getAllCategories() {

        List<ComplaintCategory> categories = new ArrayList<>();

        String sql = "SELECT * FROM COMPLAINTCATEGORY";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ComplaintCategory category = new ComplaintCategory();

                category.setCatID(rs.getInt("catID"));
                category.setCatName(rs.getString("catName"));
                category.setDefaultPriority(rs.getString("defaultPriority"));
                category.setDepartID(rs.getInt("departID"));

                categories.add(category);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return categories;
    }

    // Get categories by department ID
    public List<ComplaintCategory> getCategoriesByDepartment(int departID) {

        List<ComplaintCategory> categories = new ArrayList<>();

        String sql = "SELECT * FROM COMPLAINTCATEGORY "
                   + "WHERE departID = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, departID);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    ComplaintCategory category = new ComplaintCategory();

                    category.setCatID(rs.getInt("catID"));
                    category.setCatName(rs.getString("catName"));
                    category.setDefaultPriority(rs.getString("defaultPriority"));
                    category.setDepartID(rs.getInt("departID"));

                    categories.add(category);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return categories;
    }
}
