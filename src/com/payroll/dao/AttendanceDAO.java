package com.payroll.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.payroll.model.Attendance;
import com.payroll.model.AttendanceStatus;
import com.payroll.util.DBConnection;

public class AttendanceDAO {
	// 1. Mark attendance for an employee
	public boolean markAttendance(Attendance att) throws SQLException {
		String sql = "INSERT INTO attendance (emp_id, att_date, status) VALUES (?, ?, ?)";
		try(Connection conn = DBConnection.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql)) {
			
			ps.setInt(1, att.getEmpId());
			// Convert Java LocalDate to SQL Date
			ps.setDate(2, Date.valueOf(att.getAttDate()));
			// Convert AttendanceStatus enum to String for DB insert
			ps.setString(3, att.getStatus().name());
			
			return ps.executeUpdate() > 0;
		}
	}
	
	// 2. Get attendance records for one employee
	public List<Attendance> getAttendanceByEmpId(int empId) throws SQLException{
		List<Attendance> list = new ArrayList<>();
		String sql = "SELECT id, emp_id, att_date, status FROM attendance WHERE emp_id = ? ORDER BY att_date";
		
		try(Connection conn = DBConnection.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql)) {
			
			ps.setInt(1, empId);
			
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				list.add(new Attendance(
					rs.getInt("id"),
					rs.getInt("emp_id"),
					// Convert SQL Date back to Java LocalDate
					rs.getDate("att_date").toLocalDate(),
					// Convert DB status text to AttendanceStatus enum
					AttendanceStatus.valueOf(rs.getString("status"))
				));
			}
			
		}
		return list;
	}
	
	// 3. Get all attendance records (for Admin)
	public List<Attendance> getAllAttendanceRecords() throws SQLException {
		List<Attendance> list = new ArrayList<>();
		String sql = "SELECT id, emp_id, att_date, status FROM attendance ORDER BY att_date";
		
		try(Connection conn =  DBConnection.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql)) { 
			
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				list.add(new Attendance(
					rs.getInt("id"),
					rs.getInt("emp_id"),
					rs.getDate("att_date").toLocalDate(),
					AttendanceStatus.valueOf(rs.getString("status"))
				));
			}
		}
		return list;
	}
}
