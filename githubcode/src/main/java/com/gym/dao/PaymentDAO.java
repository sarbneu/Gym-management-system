package com.gym.dao;

import com.gym.model.Payment;
import com.gym.util.DatabaseConnection;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PaymentDAO {
    
    private Connection getConn() {
        return DatabaseConnection.getInstance().getConnection();
    }
    
    public boolean addPayment(Payment payment) {
        String sql = "INSERT INTO payments (paymentID, memberID, amount, paymentDate, method, status, receiptNo) " +
                     "VALUES (?,?,?,?,?,?,?)";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, payment.getPaymentID());
            ps.setString(2, payment.getMemberID());
            ps.setDouble(3, payment.getAmount());
            ps.setDate(4, Date.valueOf(payment.getPaymentDate()));
            ps.setString(5, payment.getMethod());
            ps.setString(6, payment.getStatus());
            ps.setString(7, payment.getReceiptNo());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error adding payment: " + e.getMessage());
            return false;
        }
    }
    
    public List<Payment> getAllPayments() {
        List<Payment> payments = new ArrayList<>();
        String sql = "SELECT * FROM payments ORDER BY paymentDate DESC";
        try (Statement st = getConn().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Payment p = new Payment(
                    rs.getString("paymentID"),
                    rs.getString("memberID"),
                    rs.getDouble("amount"),
                    rs.getDate("paymentDate").toLocalDate(),
                    rs.getString("method"),
                    rs.getString("status"),
                    rs.getString("receiptNo")
                );
                payments.add(p);
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving payments: " + e.getMessage());
        }
        return payments;
    }
    
    public double getTotalRevenue() {
        String sql = "SELECT SUM(amount) as total FROM payments WHERE status='Paid'";
        try (Statement st = getConn().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getDouble("total");
            }
        } catch (SQLException e) {
            System.err.println("Error calculating revenue: " + e.getMessage());
        }
        return 0;
    }
    
    public int getPaidPayments() {
        String sql = "SELECT COUNT(*) as count FROM payments WHERE status='Paid'";
        try (Statement st = getConn().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt("count");
            }
        } catch (SQLException e) {
            System.err.println("Error counting paid payments: " + e.getMessage());
        }
        return 0;
    }
    
    public int getPendingPayments() {
        String sql = "SELECT COUNT(*) as count FROM payments WHERE status='Pending'";
        try (Statement st = getConn().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt("count");
            }
        } catch (SQLException e) {
            System.err.println("Error counting pending payments: " + e.getMessage());
        }
        return 0;
    }
}
