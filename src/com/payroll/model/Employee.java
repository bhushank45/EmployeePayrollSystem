package com.payroll.model;

import java.math.BigDecimal;

public class Employee {
	private int id;
	private int userId;
	private String name;
	private String department;
	private String designation;
	private BigDecimal basicSalary;

	public Employee() {
	}

	public Employee(int id, int userId, String name, String department, String designation, BigDecimal basicSalary) {
		this.id = id;
		this.userId = userId;
		this.name = name;
		this.department = department;
		this.designation = designation;
		this.basicSalary = basicSalary;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public BigDecimal getBasicSalary() {
		return basicSalary;
	}

	public void setBasicSalary(BigDecimal basicSalary) {
		this.basicSalary = basicSalary;
	}

	@Override
	public String toString() {
		return "Employee{id=" + id + ", userId=" + userId + ", name='" + name + "', department='" + department
				+ "', designation='" + designation + "', basicSalary=" + basicSalary + "}";
	}
}