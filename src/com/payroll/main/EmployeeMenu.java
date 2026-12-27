package com.payroll.main;

import java.sql.SQLException;

import com.payroll.dao.EmployeeDAO;
import com.payroll.model.Employee;
import com.payroll.model.User;
import com.payroll.util.InputUtil;

public class EmployeeMenu {
	
	private static final EmployeeDAO empDAO = new EmployeeDAO();
	
	public static void show(User user) throws SQLException {
		Employee myEmp = null;
		for(Employee e : empDAO.getAllEmployees()) {
			if(e.getUserId() == user.getId()) {
				myEmp = e;
				break;
			}
		}
		
		if(myEmp == null) {
			System.out.println("No employee profile linked to this account");
			return;
		}
		
		while(true) {
			System.out.println("\n*** Employee Menu (" + myEmp.getName() + ")***");
			System.out.println("1. View my profile");
			System.out.println("2. Logout");
			System.out.print("Choose option: ");
			int choice = InputUtil.readInt();
			
			switch (choice) {
			case 1:
				viewMyProfile(myEmp);
				break;
				
			case 2:
				System.out.println("Logged out");
				return;

			default:
				System.out.println("Invalid option");
			}
		}
	}
	
	//Option 1
	public static void viewMyProfile(Employee emp) {
		System.out.println("\n---My Profile---");
		System.out.println("ID: " + emp.getId());
        System.out.println("Name: " + emp.getName());
        System.out.println("Department: " + emp.getDepartment());
        System.out.println("Designation: " + emp.getDesignation());
        System.out.println("Basic Salary: " + emp.getBasicSalary());	
	}
}
