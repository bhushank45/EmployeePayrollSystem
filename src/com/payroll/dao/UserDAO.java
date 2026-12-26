package com.payroll.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.payroll.model.Role;
import com.payroll.model.User;
import com.payroll.util.DBConnection;

public class UserDAO {

	// 1. Check email & password for login
	public User login(String email, String password) throws SQLException {
		String sql = "SELECT id, email, password, role FROM users WHERE email = ? AND password = ?";

		try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setString(1, email);
			ps.setString(2, password);

			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				return new User(
						rs.getInt("id"),
						rs.getString("email"),
						rs.getString("password"),
						// Convert DB role text (e.g., "ADMIN") to Role enum
						Role.valueOf(rs.getString("role"))
				);
			}
		}
		return null;
	}

	// 2. Add a new user
	public boolean createUser(User user) throws SQLException {
		String sql = "INSERT INTO users (email, password, role) VALUES (?, ?, ?)";

		try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setString(1, user.getEmail());
			ps.setString(2, user.getPassword());
			// Convert Role enum to String (e.g., "ADMIN") for DB insert
			ps.setString(3, user.getRole().name());

			return ps.executeUpdate() > 0;
		}
	}
}