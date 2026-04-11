package com.gym.dao;

import com.gym.model.Equipment;
import com.gym.util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EquipmentDAO {
    
    private Connection getConn() {
        return DatabaseConnection.getInstance().getConnection();
    }
    
    public boolean addEquipment(Equipment equipment) {
        String sql = "INSERT INTO equipment (equipmentID, equipmentName, category, status, lastMaintDate, cost, purchaseDate) " +
                     "VALUES (?,?,?,?,?,?,?)";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, equipment.getEquipmentID());
            ps.setString(2, equipment.getEquipmentName());
            ps.setString(3, equipment.getCategory());
            ps.setString(4, equipment.getStatus());
            ps.setDate(5, equipment.getLastMaintDate() != null ? Date.valueOf(equipment.getLastMaintDate()) : null);
            ps.setDouble(6, equipment.getCost());
            ps.setDate(7, equipment.getPurchaseDate() != null ? Date.valueOf(equipment.getPurchaseDate()) : null);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error adding equipment: " + e.getMessage());
            return false;
        }
    }
    
    public List<Equipment> getAllEquipment() {
        List<Equipment> equipments = new ArrayList<>();
        String sql = "SELECT * FROM equipment";
        try (Statement st = getConn().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Equipment e = new Equipment(
                    rs.getString("equipmentID"),
                    rs.getString("equipmentName"),
                    rs.getString("category"),
                    rs.getString("status"),
                    rs.getDate("lastMaintDate") != null ? rs.getDate("lastMaintDate").toLocalDate() : null,
                    rs.getDouble("cost"),
                    rs.getDate("purchaseDate") != null ? rs.getDate("purchaseDate").toLocalDate() : null
                );
                equipments.add(e);
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving equipment: " + e.getMessage());
        }
        return equipments;
    }
    
    public boolean updateEquipment(Equipment equipment) {
        String sql = "UPDATE equipment SET equipmentName=?, category=?, status=?, lastMaintDate=?, cost=? WHERE equipmentID=?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, equipment.getEquipmentName());
            ps.setString(2, equipment.getCategory());
            ps.setString(3, equipment.getStatus());
            ps.setDate(4, equipment.getLastMaintDate() != null ? Date.valueOf(equipment.getLastMaintDate()) : null);
            ps.setDouble(5, equipment.getCost());
            ps.setString(6, equipment.getEquipmentID());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating equipment: " + e.getMessage());
            return false;
        }
    }
    
    public int getMaintenanceCount() {
        String sql = "SELECT COUNT(*) as count FROM equipment WHERE status='Maintenance'";
        try (Statement st = getConn().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt("count");
            }
        } catch (SQLException e) {
            System.err.println("Error counting maintenance equipment: " + e.getMessage());
        }
        return 0;
    }
}
