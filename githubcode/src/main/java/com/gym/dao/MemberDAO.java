package com.gym.dao;

import com.gym.model.Member;
import com.gym.util.DatabaseConnection;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * MemberDAO - Data Access Object Pattern
 * Abstracts all SQL operations from controllers
 * Uses PreparedStatement to prevent SQL injection
 */
public class MemberDAO {
    
    private Connection getConn() {
        return DatabaseConnection.getInstance().getConnection();
    }
    
    // CREATE - Add new member
    public boolean addMember(Member member) {
        String sql = "INSERT INTO members (memberID, firstName, lastName, email, phone, joinDate, status, membershipType, address) " +
                     "VALUES (?,?,?,?,?,?,?,?,?)";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, member.getMemberID());
            ps.setString(2, member.getName().split(" ")[0]);
            ps.setString(3, member.getName().contains(" ") ? member.getName().split(" ")[1] : "");
            ps.setString(4, member.getEmail());
            ps.setString(5, member.getPhone());
            ps.setDate(6, Date.valueOf(member.getJoinDate()));
            ps.setString(7, member.getStatus());
            ps.setString(8, member.getMembershipType());
            ps.setString(9, member.getAddress());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error adding member: " + e.getMessage());
            return false;
        }
    }
    
    // READ - Get all members
    public List<Member> getAllMembers() {
        List<Member> members = new ArrayList<>();
        String sql = "SELECT * FROM members";
        try (Statement st = getConn().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Member m = new Member(
                    rs.getString("memberID"),
                    rs.getString("firstName") + " " + rs.getString("lastName"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getDate("joinDate").toLocalDate(),
                    rs.getString("status"),
                    rs.getString("membershipType"),
                    rs.getString("address")
                );
                members.add(m);
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving members: " + e.getMessage());
        }
        return members;
    }
    
    // UPDATE - Update member
    public boolean updateMember(Member member) {
        String sql = "UPDATE members SET firstName=?, lastName=?, email=?, phone=?, status=?, membershipType=?, address=? WHERE memberID=?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, member.getName().split(" ")[0]);
            ps.setString(2, member.getName().contains(" ") ? member.getName().split(" ")[1] : "");
            ps.setString(3, member.getEmail());
            ps.setString(4, member.getPhone());
            ps.setString(5, member.getStatus());
            ps.setString(6, member.getMembershipType());
            ps.setString(7, member.getAddress());
            ps.setString(8, member.getMemberID());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating member: " + e.getMessage());
            return false;
        }
    }
    
    // DELETE - Delete member
    public boolean deleteMember(String memberID) {
        String sql = "DELETE FROM members WHERE memberID = ?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, memberID);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting member: " + e.getMessage());
            return false;
        }
    }
    
    // Get total member count
    public int getTotalMembers() {
        String sql = "SELECT COUNT(*) as count FROM members";
        try (Statement st = getConn().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt("count");
            }
        } catch (SQLException e) {
            System.err.println("Error counting members: " + e.getMessage());
        }
        return 0;
    }
}
