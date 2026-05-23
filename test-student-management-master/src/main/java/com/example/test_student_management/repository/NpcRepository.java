package com.example.test_student_management.repository;

import com.example.test_student_management.model.Npc;
import com.example.test_student_management.util.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class NpcRepository {

    
    public int countAll() throws SQLException {
        String sql = "SELECT COUNT(*) AS total FROM npcs";
        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            if (rs.next()) return rs.getInt("total");
            return 0;
        }
    }

    public List<Npc> findPage(int limit, int offset) throws SQLException {
        String sql = "SELECT id, campaign_id, name, affiliation, backstory FROM npcs ORDER BY id DESC LIMIT ? OFFSET ?";
        List<Npc> npcs = new ArrayList<>();
        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, limit);
            statement.setInt(2, offset);
            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) {
                    npcs.add(new Npc(
                            rs.getInt("id"),
                            rs.getInt("campaign_id"),
                            rs.getString("name"),
                            rs.getString("affiliation"),
                            rs.getString("backstory")
                    ));
                }
            }
        }
        return npcs;
    }

    public void insert(Npc npc) throws SQLException {
        String sql = "INSERT INTO npcs (campaign_id, name, affiliation, backstory) VALUES (?, ?, ?, ?)";
        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, npc.getCampaignId());
            statement.setString(2, npc.getName());
            statement.setString(3, npc.getAffiliation());
            statement.setString(4, npc.getBackstory());
            statement.executeUpdate();
        }
    }

    public void update(Npc npc) throws SQLException {
        String sql = "UPDATE npcs SET campaign_id = ?, name = ?, affiliation = ?, backstory = ? WHERE id = ?";
        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, npc.getCampaignId());
            statement.setString(2, npc.getName());
            statement.setString(3, npc.getAffiliation());
            statement.setString(4, npc.getBackstory());
            statement.setInt(5, npc.getId());
            statement.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement("DELETE FROM npcs WHERE id = ?")) {
            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }
}