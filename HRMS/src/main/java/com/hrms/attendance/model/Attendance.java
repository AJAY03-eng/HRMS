package com.hrms.attendance.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;


public class Attendance {

    private int attendanceId;
    private int userId;
    private LocalDateTime date;
    private LocalDateTime checkIn;
    private LocalDateTime checkOut;
    private LocalDateTime lunchIn;
    private LocalDateTime lunchOut;
    private BigDecimal workingHours;
    private BigDecimal productionHours;
    private BigDecimal overtimeHours;
    private BigDecimal breakHours;
    private int late;
    private String status;
	public int getAttendanceId() {
		return attendanceId;
	}
	public void setAttendanceId(int attendanceId) {
		this.attendanceId = attendanceId;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public LocalDateTime getDate() {
		return date;
	}
	public void setDate(LocalDateTime date) {
		this.date = date;
	}
	public LocalDateTime getCheckIn() {
		return checkIn;
	}
	public void setCheckIn(LocalDateTime checkIn) {
		this.checkIn = checkIn;
	}
	public LocalDateTime getCheckOut() {
		return checkOut;
	}
	public void setCheckOut(LocalDateTime checkOut) {
		this.checkOut = checkOut;
	}
	public LocalDateTime getLunchIn() {
		return lunchIn;
	}
	public void setLunchIn(LocalDateTime lunchIn) {
		this.lunchIn = lunchIn;
	}
	public LocalDateTime getLunchOut() {
		return lunchOut;
	}
	public void setLunchOut(LocalDateTime lunchOut) {
		this.lunchOut = lunchOut;
	}
	public BigDecimal getWorkingHours() {
		return workingHours;
	}
	public void setWorkingHours(BigDecimal workingHours) {
		this.workingHours = workingHours;
	}
	public BigDecimal getProductionHours() {
		return productionHours;
	}
	public void setProductionHours(BigDecimal productionHours) {
		this.productionHours = productionHours;
	}
	public BigDecimal getOvertimeHours() {
		return overtimeHours;
	}
	public void setOvertimeHours(BigDecimal overtimeHours) {
		this.overtimeHours = overtimeHours;
	}
	public BigDecimal getBreakHours() {
		return breakHours;
	}
	public void setBreakHours(BigDecimal breakHours) {
		this.breakHours = breakHours;
	}
	public int getLate() {
		return late;
	}
	public void setLate(int late) {
		this.late = late;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Attendance(int attendanceId, int userId, LocalDateTime date, LocalDateTime checkIn, LocalDateTime checkOut,
			LocalDateTime lunchIn, LocalDateTime lunchOut, BigDecimal workingHours, BigDecimal productionHours,
			BigDecimal overtimeHours, BigDecimal breakHours, int late, String status) {
		super();
		this.attendanceId = attendanceId;
		this.userId = userId;
		this.date = date;
		this.checkIn = checkIn;
		this.checkOut = checkOut;
		this.lunchIn = lunchIn;
		this.lunchOut = lunchOut;
		this.workingHours = workingHours;
		this.productionHours = productionHours;
		this.overtimeHours = overtimeHours;
		this.breakHours = breakHours;
		this.late = late;
		this.status = status;
	}
	public Attendance() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Attendance [attendanceId=" + attendanceId + ", userId=" + userId + ", date=" + date + ", checkIn="
				+ checkIn + ", checkOut=" + checkOut + ", lunchIn=" + lunchIn + ", lunchOut=" + lunchOut
				+ ", workingHours=" + workingHours + ", productionHours=" + productionHours + ", overtimeHours="
				+ overtimeHours + ", breakHours=" + breakHours + ", late=" + late + ", status=" + status + "]";
	}
    
    
    

    

}