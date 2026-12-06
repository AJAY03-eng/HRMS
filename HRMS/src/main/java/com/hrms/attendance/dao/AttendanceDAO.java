package com.hrms.attendance.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.hrms.attendance.interfaces.IAttendanceDAO;
import com.hrms.attendance.model.Attendance;
import com.hrms.util.DBConnection;

public class AttendanceDAO implements IAttendanceDAO {

    @Override
    public List<Attendance> getAttendanceByUserId(int userId)
            throws SQLException {

        List<Attendance> attendanceList = new ArrayList<>();

        String procedure = "{CALL GetAttendanceByUserId(?)}";

        try (Connection con = DBConnection.getConnection();
             CallableStatement cs = con.prepareCall(procedure)) {

            cs.setInt(1, userId);

            try (ResultSet rs = cs.executeQuery()) {

                while (rs.next()) {

                    Attendance attendance = new Attendance();

                    attendance.setAttendanceId(rs.getInt("AttendanceId"));
                    attendance.setUserId(rs.getInt("UserId"));

                    attendance.setDate(
                        rs.getObject("Date", LocalDateTime.class));

                    attendance.setCheckIn(
                        rs.getObject("CheckIn", LocalDateTime.class));

                    attendance.setCheckOut(
                        rs.getObject("CheckOut", LocalDateTime.class));

                    attendance.setLunchIn(
                        rs.getObject("LunchIn", LocalDateTime.class));

                    attendance.setLunchOut(
                        rs.getObject("LunchOut", LocalDateTime.class));

                    attendance.setWorkingHours(
                        rs.getBigDecimal("WorkingHours"));

                    attendance.setProductionHours(
                        rs.getBigDecimal("ProductionHours"));

                    attendance.setOvertimeHours(
                        rs.getBigDecimal("OvertimeHours"));

                    attendance.setBreakHours(
                        rs.getBigDecimal("BreakHours"));

                    attendance.setLate(rs.getInt("Late"));
                    attendance.setStatus(rs.getString("Status"));

                    attendanceList.add(attendance);
                }
            }
        }

        return attendanceList;
    }
    
    @Override
    public void checkIn(int userId) throws SQLException {

        String procedure = "{CALL EmployeeCheckIn(?)}";

        try (Connection con = DBConnection.getConnection();
             CallableStatement cs = con.prepareCall(procedure)) {

            cs.setInt(1, userId);

            cs.executeUpdate();
        }
    }
    
    @Override
    public void lunchIn(int userId) throws SQLException {

        String procedure = "{CALL EmployeeLunchIn(?)}";

        try (Connection con = DBConnection.getConnection();
             CallableStatement cs = con.prepareCall(procedure)) {

            cs.setInt(1, userId);

            cs.executeUpdate();
        }
    }
    
    @Override
    public void lunchOut(int userId) throws SQLException {

        String procedure = "{CALL EmployeeLunchOut(?)}";

        try (Connection con = DBConnection.getConnection();
             CallableStatement cs = con.prepareCall(procedure)) {

            cs.setInt(1, userId);

            cs.executeUpdate();
        }
    }
    
    @Override
    public void checkOut(int userId) throws SQLException {

        String procedure = "{CALL EmployeeCheckOut(?)}";

        try (Connection con = DBConnection.getConnection();
             CallableStatement cs = con.prepareCall(procedure)) {

            cs.setInt(1, userId);

            cs.executeUpdate();
        }
    }
    
    
    
}