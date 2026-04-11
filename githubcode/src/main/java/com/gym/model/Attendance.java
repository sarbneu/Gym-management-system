package com.gym.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Attendance {
    
    private String attendanceID;
    private String memberID;
    private LocalDate attendanceDate;
    private LocalTime checkInTime;
    private LocalTime checkOutTime;
    private String status;
    
    public Attendance(String attendanceID, String memberID, LocalDate attendanceDate,
                      LocalTime checkInTime, LocalTime checkOutTime, String status) {
        this.attendanceID = attendanceID;
        this.memberID = memberID;
        this.attendanceDate = attendanceDate;
        this.checkInTime = checkInTime;
        this.checkOutTime = checkOutTime;
        this.status = status;
    }
    
    // Getters and Setters
    public String getAttendanceID() { return attendanceID; }
    public String getMemberID() { return memberID; }
    public LocalDate getAttendanceDate() { return attendanceDate; }
    public LocalTime getCheckInTime() { return checkInTime; }
    public LocalTime getCheckOutTime() { return checkOutTime; }
    public String getStatus() { return status; }
    
    public void setCheckOutTime(LocalTime checkOutTime) { this.checkOutTime = checkOutTime; }
    public void setStatus(String status) { this.status = status; }
}
