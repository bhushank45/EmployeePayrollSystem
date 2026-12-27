package com.payroll.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.payroll.model.Employee;
import com.payroll.util.DBConnection;

public class EmployeeDAO {
	// add a new employee
	public boolean addEmployee(Employee emp) throws SQLException {
		String sql = "INSERT INTO employees (user_id, name, department, designation, basic_salary) VALUES (?, ?, ?, ?, ?)";
		try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, emp.getUserId());
			ps.setString(2, emp.getName());
			ps.setString(3, emp.getDepartment());
			ps.setString(4, emp.getDesignation());
			ps.setBigDecimal(5, emp.getBasicSalary());

			return ps.executeUpdate() > 0;
		}
	}

	// get all employee
	public List<Employee> getAllEmployees() throws SQLException {
		List<Employee> list = new ArrayList<>();
		String sql = "SELECT id, user_id, name, department, designation, basic_salary FROM employees";

		try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				list.add(new Employee(
						rs.getInt("id"),
						rs.getInt("user_id"),
						rs.getString("name"),
						rs.getString("department"),
						rs.getString("designation"),
						rs.getBigDecimal("basic_salary")
					));

			}
		}
		return list;
	}

	// 3. Get one employee by id
	public Employee getEmployeeById(int id) throws SQLException{
		String sql = "SELECT id, user_id, name, department, designation, basic_salary FROM employees WHERE id = ?";
		try(Connection conn = DBConnection.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql)) {
			
			ps.setInt(1, id);
			
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				return new Employee(
					rs.getInt("id"),
					rs.getInt("user_id"),
					rs.getString("name"),
					rs.getString("department"),
					rs.getString("designation"),
					rs.getBigDecimal("basic_salary")
				);
						
			}
		}
		return null;
	}

	// 4. Update employee details
	public boolean updateEmployee(Employee emp) throws SQLException {
		String sql = "UPDATE employees SET name = ? , department = ?, designation = ?, basic_salary = ? WHERE id = ?";
		try(Connection conn = DBConnection.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql)){
			ps.setString(1, emp.getName());
			ps.setString(2, emp.getDepartment());
			ps.setString(3, emp.getDesignation());
			ps.setBigDecimal(4, emp.getBasicSalary());
			ps.setInt(5, emp.getId());
			
			return ps.executeUpdate() > 0;
		}
		
	}

	// 5. Delete an employee by id
	public boolean deleteEmployee(int id) throws SQLException{
		String sql ="DELETE FROM employees WHERE id = ?";
		try(Connection conn = DBConnection.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql)) {
			
			ps.setInt(1, id);
			
			return ps.executeUpdate() > 0;
		}
	}
}
