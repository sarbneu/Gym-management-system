package com.gym.dao;

import com.gym.model.Attendance;
import com.gym.util.DatabaseConnection;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class AttendanceDAO {
    
    private Connection getConn() {
        return DatabaseConnection.getInstance().getConnection();
    }
    
    public boolean addAttendance(Attendance attendance) {
        String sql = "INSERT INTO attendance (attendanceID, memberID, attendanceDate, checkInTime, checkOutTime, status) " +
                     "VALUES (?,?,?,?,?,?)";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, attendance.getAttendanceID());
            ps.setString(2, attendance.getMemberID());
            ps.setDate(3, Date.valueOf(attendance.getAttendanceDate()));
            ps.setTime(4, attendance.getCheckInTime() != null ? Time.valueOf(attendance.getCheckInTime()) : null);
            ps.setTime(5, attendance.getCheckOutTime() != null ? Time.valueOf(attendance.getCheckOutTime()) : null);
            ps.setString(6, attendance.getStatus());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error adding attendance: " + e.getMessage());
            return false;
        }
    }
    
    public List<Attendance> getAllAttendance() {
        List<Attendance> attendances = new ArrayList<>();
        String sql = "SELECT * FROM attendance ORDER BY attendanceDate DESC";
        try (Statement st = getConn().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Attendance a = new Attendance(
                    rs.getString("attendanceID"),
                    rs.getString("memberID"),
                    rs.getDate("attendanceDate").toLocalDate(),
                    rs.getTime("checkInTime") != null ? rs.getTime("checkInTime").toLocalTime() : null,
                    rs.getTime("checkOutTime") != null ? rs.getTime("checkOutTime").toLocalTime() : null,
                    rs.getString("status")
                );
                attendances.add(a);
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving attendance: " + e.getMessage());
        }
        return attendances;
    }
    
    public int getTodayAttendance() {
        String sql = "SELECT COUNT(*) as count FROM attendance WHERE attendanceDate = CURDATE()";
        try (Statement st = getConn().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt("count");
            }
        } catch (SQLException e) {
            System.err.println("Error counting today's attendance: " + e.getMessage());
        }
        return 0;
    }
    
    public boolean updateAttendance(Attendance attendance) {
        String sql = "UPDATE attendance SET checkOutTime=?, status=? WHERE attendanceID=?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setTime(1, attendance.getCheckOutTime() != null ? Time.valueOf(attendance.getCheckOutTime()) : null);
            ps.setString(2, attendance.getStatus());
            ps.setString(3, attendance.getAttendanceID());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating attendance: " + e.getMessage());
            return false;
        }
    }
}
