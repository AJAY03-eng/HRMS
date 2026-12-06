package com.hrms.attendance.interfaces;

import java.sql.SQLException;
import java.util.List;

import com.hrms.attendance.model.Attendance;

public interface IAttendanceDAO {

    List<Attendance> getAttendanceByUserId(int userId)
            throws SQLException;
    
    void checkIn(int userId) throws SQLException;
    
    void lunchIn(int userId) throws SQLException;
    
    void lunchOut(int userId) throws SQLException;
    
    void checkOut(int userId) throws SQLException;

}