package com.hrms.attendance.service;

import java.sql.SQLException;
import java.util.List;

import com.hrms.attendance.dao.AttendanceDAO;
import com.hrms.attendance.interfaces.IAttendanceDAO;
import com.hrms.attendance.interfaces.IAttendanceService;
import com.hrms.attendance.model.Attendance;

public class AttendanceService implements IAttendanceService {

    private final IAttendanceDAO attendanceDAO;

    public AttendanceService() {
        this(new AttendanceDAO());
    }

    public AttendanceService(IAttendanceDAO attendanceDAO) {
        this.attendanceDAO = attendanceDAO;
    }

    @Override
    public List<Attendance> getAttendanceByUserId(int userId)
            throws SQLException {

        validateUserId(userId);

        return attendanceDAO.getAttendanceByUserId(userId);
    }

    @Override
    public void checkIn(int userId) throws SQLException {

        validateUserId(userId);

        attendanceDAO.checkIn(userId);
    }

    @Override
    public void lunchIn(int userId) throws SQLException {

        validateUserId(userId);

        attendanceDAO.lunchIn(userId);
    }

    @Override
    public void lunchOut(int userId) throws SQLException {

        validateUserId(userId);

        attendanceDAO.lunchOut(userId);
    }

    @Override
    public void checkOut(int userId) throws SQLException {

        validateUserId(userId);

        attendanceDAO.checkOut(userId);
    }

    private void validateUserId(int userId) {

        if (userId <= 0) {
            throw new IllegalArgumentException("Invalid User ID");
        }
    }
}