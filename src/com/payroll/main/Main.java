package com.payroll.main;

import java.sql.SQLException;

import com.payroll.dao.UserDAO;
import com.payroll.model.Role;
import com.payroll.model.User;
import com.payroll.util.InputUtil;

public class Main {

	private static final UserDAO userDAO = new UserDAO();

	public static void main(String[] args) {
		while (true) {
			System.out.println("\n***Employee Payroll System***");
			System.out.println("1. Login");
			System.out.println("2. Exit");
			System.out.print("Choose option: ");
			int choice = InputUtil.readInt();

			if (choice == 1) {
				handleLogin();
			} else if (choice == 2) {
				System.out.println("Exiting... Goodbye!");
				break;
			} else {
				System.out.println("Invalid Option");
			}
		}
		InputUtil.close();

	}

	// Login
	private static void handleLogin() {
		String email = InputUtil.readString("Email: ");	
		String password = InputUtil.readString("Password: ");
		
		try {
			User user = userDAO.login(email, password);
			if(user == null) {
				System.out.println("Invalid email or password");
				return;
			}
			
			System.out.println("\nLogin Successful! Role: "+ user.getRole());
			
			if(user.getRole() == Role.ADMIN) {
			    System.out.println("Admin menu will be added next.");
			} else if(user.getRole() == Role.EMPLOYEE) {
			    EmployeeMenu.show(user);
			}
			
		} catch (SQLException e) {
			System.out.println("Database error: "+ e.getMessage());
		}
	}

}