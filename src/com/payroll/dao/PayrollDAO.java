package com.payroll.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.payroll.util.DBConnection;
import com.payroll.model.Payroll;

public class PayrollDAO {
	// 1. Save a generated payslip
	public boolean addPayroll(Payroll p) throws SQLException {
		String sql = "INSERT INTO payroll (emp_id, month, present_days, gross_salary, deductions, net_salary) "
				   + "VALUES (?, ?, ?, ?, ?, ?)";
		
		try(Connection conn = DBConnection.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql)) {
			
			ps.setInt(1, p.getEmpId());
			ps.setString(2, p.getMonth());
			ps.setBigDecimal(3, p.getPresentDays());
			ps.setBigDecimal(4, p.getGrossSalary());
			ps.setBigDecimal(5, p.getDeductions());
			ps.setBigDecimal(6, p.getNetSalary());
			
			return ps.executeUpdate() > 0;
		}
	}
	
	// 2. Get all payslips for one employee
	public List<Payroll> getPayrollByEmpId(int empId) throws SQLException {
		List<Payroll> list = new ArrayList<>();
		String sql = "SELECT id, emp_id, month, present_days, gross_salary, deductions, net_salary, generated_date "
				    + "FROM payroll WHERE emp_id = ? ORDER BY generated_date DESC";
		
		try(Connection conn = DBConnection.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql)) {
			
			ps.setInt(1, empId);
			
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				list.add(new Payroll(
					rs.getInt("id"),
					rs.getInt("emp_id"),
					rs.getString("month"),
					rs.getBigDecimal("present_days"),
					rs.getBigDecimal("gross_salary"),
					rs.getBigDecimal("deductions"),
					rs.getBigDecimal("net_salary"),
					rs.getTimestamp("generated_date")
				));
			}
		}
		
		return list;
	}

	// 3. Get all payslips (for Admin) 
	public List<Payroll> getAllPayrolls() throws SQLException{
		List<Payroll> list = new ArrayList<>();
		String sql = "SELECT id, emp_id, month, present_days, gross_salary, deductions, net_salary, generated_date "
					+ "FROM payroll ORDER BY generated_date DESC";
		
		try(Connection conn = DBConnection.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql)) {
			
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				list.add(new Payroll(
					rs.getInt("id"),
					rs.getInt("emp_id"),
					rs.getString("month"),
					rs.getBigDecimal("present_days"),
					rs.getBigDecimal("gross_salary"),
					rs.getBigDecimal("deductions"),
					rs.getBigDecimal("net_salary"),
					rs.getTimestamp("generated_date")
				));
			}
		}
		
		return list;
	}
}
