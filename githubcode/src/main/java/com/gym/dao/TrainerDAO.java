package com.gym.dao;

import com.gym.model.Trainer;
import com.gym.util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TrainerDAO {
    
    private Connection getConn() {
        return DatabaseConnection.getInstance().getConnection();
    }
    
    public boolean addTrainer(Trainer trainer) {
        String sql = "INSERT INTO trainers (trainerID, name, specialization, phone, experience, availability) " +
                     "VALUES (?,?,?,?,?,?)";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, trainer.getTrainerID());
            ps.setString(2, trainer.getName());
            ps.setString(3, trainer.getSpecialization());
            ps.setString(4, trainer.getPhone());
            ps.setInt(5, trainer.getExperience());
            ps.setString(6, trainer.getAvailability());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error adding trainer: " + e.getMessage());
            return false;
        }
    }
    
    public List<Trainer> getAllTrainers() {
        List<Trainer> trainers = new ArrayList<>();
        String sql = "SELECT * FROM trainers";
        try (Statement st = getConn().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Trainer t = new Trainer(
                    rs.getString("trainerID"),
                    rs.getString("name"),
                    rs.getString("email") != null ? rs.getString("email") : "",
                    rs.getString("phone"),
                    rs.getString("specialization"),
                    rs.getInt("experience"),
                    rs.getString("availability")
                );
                trainers.add(t);
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving trainers: " + e.getMessage());
        }
        return trainers;
    }
    
    public boolean updateTrainer(Trainer trainer) {
        String sql = "UPDATE trainers SET name=?, specialization=?, phone=?, experience=?, availability=? WHERE trainerID=?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, trainer.getName());
            ps.setString(2, trainer.getSpecialization());
            ps.setString(3, trainer.getPhone());
            ps.setInt(4, trainer.getExperience());
            ps.setString(5, trainer.getAvailability());
            ps.setString(6, trainer.getTrainerID());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating trainer: " + e.getMessage());
            return false;
        }
    }
    
    public boolean deleteTrainer(String trainerID) {
        String sql = "DELETE FROM trainers WHERE trainerID = ?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, trainerID);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting trainer: " + e.getMessage());
            return false;
        }
    }
    
    public int getTotalTrainers() {
        String sql = "SELECT COUNT(*) as count FROM trainers";
        try (Statement st = getConn().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt("count");
            }
        } catch (SQLException e) {
            System.err.println("Error counting trainers: " + e.getMessage());
        }
        return 0;
    }
}
