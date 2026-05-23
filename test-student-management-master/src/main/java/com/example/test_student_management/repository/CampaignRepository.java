package com.example.test_student_management.repository;

import com.example.test_student_management.model.Campaign;
import com.example.test_student_management.util.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CampaignRepository {
    public List<Campaign> findAll() throws SQLException {
        String sql = "SELECT id, title, setting, description FROM campaigns ORDER BY title";
        List<Campaign> campaigns = new ArrayList<>();
        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            while (rs.next()) {
                campaigns.add(new Campaign(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("setting"),
                        rs.getString("description")
                ));
            }
        }
        return campaigns;
    }
}