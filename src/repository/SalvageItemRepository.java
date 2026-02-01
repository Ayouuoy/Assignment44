package repository;

import exceptions.DatabaseOperationException;
import utils.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SalvageItemRepository {

    public void create(String name, double value, int danger, int missionId) {

        String sql = """
            INSERT INTO salvage_items(name, value, danger_level, mission_id)
            VALUES (?, ?, ?, ?)
        """;

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setDouble(2, value);
            ps.setInt(3, danger);
            ps.setInt(4, missionId);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DatabaseOperationException("Cannot create item", e);
        }
    }

    public void delete(int id) {

        String sql = "DELETE FROM salvage_items WHERE id = ?";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DatabaseOperationException("Cannot delete item", e);
        }
    }

}
