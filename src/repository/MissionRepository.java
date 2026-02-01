package repository;

import exceptions.DatabaseOperationException;
import utils.DatabaseConnection;

import java.sql.*;

public class MissionRepository {

    public void create(String name, int planetId) {
        String sql = "INSERT INTO missions(name, planet_id, active) VALUES (?, ?, true)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setInt(2, planetId);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DatabaseOperationException("Failed to create mission", e);
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM missions WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DatabaseOperationException("Failed to delete mission", e);
        }
    }

}
