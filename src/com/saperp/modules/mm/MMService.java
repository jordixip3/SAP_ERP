package com.saperp.modules.mm;

import com.saperp.core.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MMService {

    public List<Material> getAllMaterials() {
        List<Material> materials = new ArrayList<>();
        Connection conn = DatabaseConnection.getInstance().getConnection();

        if (conn == null)
            return materials;

        String sql = "SELECT * FROM materials ORDER BY material_code";

        try (Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Material mat = new Material(
                        rs.getInt("id"),
                        rs.getString("material_code"),
                        rs.getString("material_name"),
                        rs.getString("description"),
                        rs.getString("category"),
                        rs.getString("unit_of_measure"),
                        rs.getDouble("unit_price"),
                        rs.getInt("reorder_level"));
                materials.add(mat);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching materials: " + e.getMessage());
        }

        return materials;
    }

    public boolean addMaterial(Material material) {
        Connection conn = DatabaseConnection.getInstance().getConnection();

        if (conn == null)
            return false;

        String sql = "INSERT INTO materials (material_code, material_name, description, category, " +
                "unit_of_measure, unit_price, reorder_level) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, material.getMaterialCode());
            stmt.setString(2, material.getMaterialName());
            stmt.setString(3, material.getDescription());
            stmt.setString(4, material.getCategory());
            stmt.setString(5, material.getUnitOfMeasure());
            stmt.setDouble(6, material.getUnitPrice());
            stmt.setInt(7, material.getReorderLevel());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error adding material: " + e.getMessage());
            return false;
        }
    }

    public List<Inventory> getAllInventory() {
        List<Inventory> inventory = new ArrayList<>();
        Connection conn = DatabaseConnection.getInstance().getConnection();

        if (conn == null)
            return inventory;

        String sql = "SELECT i.*, m.material_code, m.material_name FROM inventory i " +
                "LEFT JOIN materials m ON i.material_id = m.id " +
                "ORDER BY m.material_code";

        try (Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Inventory inv = new Inventory(
                        rs.getInt("id"),
                        rs.getInt("material_id"),
                        rs.getString("warehouse"),
                        rs.getInt("quantity"));
                inv.setMaterialCode(rs.getString("material_code"));
                inv.setMaterialName(rs.getString("material_name"));
                inventory.add(inv);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching inventory: " + e.getMessage());
        }

        return inventory;
    }

    public boolean updateInventory(int materialId, String warehouse, int quantityChange) {
        Connection conn = DatabaseConnection.getInstance().getConnection();

        if (conn == null)
            return false;

        // Check if inventory record exists
        String checkSql = "SELECT id, quantity FROM inventory WHERE material_id = ? AND warehouse = ?";
        String updateSql = "UPDATE inventory SET quantity = quantity + ? WHERE material_id = ? AND warehouse = ?";
        String insertSql = "INSERT INTO inventory (material_id, warehouse, quantity) VALUES (?, ?, ?)";

        try (PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
            checkStmt.setInt(1, materialId);
            checkStmt.setString(2, warehouse);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                // Update existing record
                try (PreparedStatement updateStmt = conn.prepareStatement(updateSql)) {
                    updateStmt.setInt(1, quantityChange);
                    updateStmt.setInt(2, materialId);
                    updateStmt.setString(3, warehouse);
                    return updateStmt.executeUpdate() > 0;
                }
            } else {
                // Insert new record
                try (PreparedStatement insertStmt = conn.prepareStatement(insertSql)) {
                    insertStmt.setInt(1, materialId);
                    insertStmt.setString(2, warehouse);
                    insertStmt.setInt(3, quantityChange);
                    return insertStmt.executeUpdate() > 0;
                }
            }
        } catch (SQLException e) {
            System.err.println("Error updating inventory: " + e.getMessage());
            return false;
        }
    }

    public int getTotalStock(int materialId) {
        Connection conn = DatabaseConnection.getInstance().getConnection();

        if (conn == null)
            return 0;

        String sql = "SELECT SUM(quantity) as total FROM inventory WHERE material_id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, materialId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt("total");
            }
        } catch (SQLException e) {
            System.err.println("Error calculating stock: " + e.getMessage());
        }

        return 0;
    }
}
