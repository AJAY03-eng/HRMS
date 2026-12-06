package com.hrms.attendance.controller;

import java.io.IOException; 
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import com.hrms.attendance.interfaces.IAttendanceService;
import com.hrms.attendance.model.Attendance;
import com.hrms.attendance.service.AttendanceService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.temporal.TemporalAdjusters;

@WebServlet("/attendance")
public class AttendanceServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final IAttendanceService attendanceService =
            new AttendanceService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {


    	
        HttpSession session = request.getSession(false);

        Integer userId = getUserId(session);

        if (userId == null) {
            response.sendError(
                HttpServletResponse.SC_UNAUTHORIZED,
                "Please login first"
            );
            return;
        }

        try {

        	List<Attendance> attendanceList =
        	        attendanceService.getAttendanceByUserId(userId);

        	LocalDate today = LocalDate.now();

        	Attendance todayAttendance = attendanceList.stream()
        	        .filter(att -> att.getDate() != null
        	                && att.getDate().toLocalDate().equals(today))
        	        .findFirst()
        	        .orElse(null);

        	request.setAttribute("attendanceList", attendanceList);

        	request.setAttribute("todayAttendance", todayAttendance);

        	request.setAttribute("todayDate", today);
        	
        	LocalDate weekStart = today.with(
        		    TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)
        		);

        		LocalDate monthStart = today.withDayOfMonth(1);

        		BigDecimal todayWorkingHours = BigDecimal.ZERO;
        		BigDecimal weekWorkingHours = BigDecimal.ZERO;
        		BigDecimal monthWorkingHours = BigDecimal.ZERO;
        		BigDecimal monthOvertimeHours = BigDecimal.ZERO;

        		for (Attendance att : attendanceList) {

        		    if (att.getDate() == null) {
        		        continue;
        		    }

        		    LocalDate date = att.getDate().toLocalDate();

        		    if (date.isAfter(today)) {
        		        continue;
        		    }

        		    if (date.equals(today)) {

        		        todayWorkingHours = todayWorkingHours.add(
        		            att.getWorkingHours()
        		        );
        		    }

        		    if (!date.isBefore(weekStart)) {

        		        weekWorkingHours = weekWorkingHours.add(
        		            att.getWorkingHours()
        		        );
        		    }

        		    if (!date.isBefore(monthStart)) {

        		        monthWorkingHours = monthWorkingHours.add(
        		            att.getWorkingHours()
        		        );

        		        monthOvertimeHours = monthOvertimeHours.add(
        		            att.getOvertimeHours()
        		        );
        		    }
        		}

        		request.setAttribute("todayWorkingHours", todayWorkingHours);
        		request.setAttribute("weekWorkingHours", weekWorkingHours);
        		request.setAttribute("monthWorkingHours", monthWorkingHours);
        		request.setAttribute("monthOvertimeHours", monthOvertimeHours);

            request.setAttribute("success", 
                session.getAttribute("success"));

            request.setAttribute("error",
                session.getAttribute("error"));

            session.removeAttribute("success");
            session.removeAttribute("error");

            if (session.getAttribute("csrfToken") == null) {
                session.setAttribute("csrfToken",
                    UUID.randomUUID().toString());
            }

			/*
			 * System.out.println("User ID: " + userId); System.out.println("Today: " +
			 * today); System.out.println("Week Start: " + weekStart);
			 * System.out.println("Month Start: " + monthStart);
			 * System.out.println("Total Records: " + attendanceList.size());
			 * System.out.println("Today Hours: " + todayWorkingHours);
			 * System.out.println("Week Hours: " + weekWorkingHours);
			 * System.out.println("Month Hours: " + monthWorkingHours);
			 */
            
            request.getRequestDispatcher(
                "/WEB-INF/views/attendance/attendance.jsp"
            ).forward(request, response);

        } catch (SQLException e) {

            log("Unable to fetch attendance", e);

            response.sendError(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                "Unable to fetch attendance records"
            );
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        Integer userId = getUserId(session);

        if (userId == null) {
            response.sendError(
                HttpServletResponse.SC_UNAUTHORIZED,
                "Please login first"
            );
            return;
        }

        String csrfToken = 
                (String) session.getAttribute("csrfToken");

        if (csrfToken == null ||
                !csrfToken.equals(request.getParameter("csrfToken"))) {

            response.sendError(
                HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        String action = request.getParameter("action");

        if (action == null) {
            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Action is required");
            return;
        }

        try {

            switch (action) {

                case "checkIn":
                    attendanceService.checkIn(userId);
                    session.setAttribute("success",
                        "Check-In Successful!");
                    break;

                case "lunchIn":
                    attendanceService.lunchIn(userId);
                    session.setAttribute("success",
                        "Lunch-In Successful!");
                    break;

                case "lunchOut":
                    attendanceService.lunchOut(userId);
                    session.setAttribute("success",
                        "Lunch-Out Successful!");
                    break;

                case "checkOut":
                    attendanceService.checkOut(userId);
                    session.setAttribute("success",
                        "Check-Out Successful!");
                    break;

                default:
                    response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Invalid attendance action");
                    return;
            }

        } catch (SQLException e) {

            if ("45000".equals(e.getSQLState())) {

                session.setAttribute("error", e.getMessage());

            } else {

                log("Attendance operation failed", e);

                session.setAttribute("error",
                    "Unable to process attendance");
            }

        } catch (IllegalArgumentException e) {

            session.setAttribute("error", e.getMessage());
        }

        response.sendRedirect(
            request.getContextPath() + "/attendance");
    }

    private Integer getUserId(HttpSession session) {

        if (session == null) {
            return null;
        }

        Object userId = session.getAttribute("userId");

        if (userId instanceof Integer id && id > 0) {
            return id;
        }

        return null;
    }
}