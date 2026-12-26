package com.payroll.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Payroll {
	private int id;
	private int empId;
	private String month;
	private BigDecimal presentDays;
	private BigDecimal grossSalary;
	private BigDecimal deductions;
	private BigDecimal netSalary;
	private Timestamp generatedDate;

	public Payroll() {
	}

	public Payroll(int id, int empId, String month, BigDecimal presentDays, BigDecimal grossSalary,
			BigDecimal deductions, BigDecimal netSalary, Timestamp generatedDate) {
		this.id = id;
		this.empId = empId;
		this.month = month;
		this.presentDays = presentDays;
		this.grossSalary = grossSalary;
		this.deductions = deductions;
		this.netSalary = netSalary;
		this.generatedDate = generatedDate;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public BigDecimal getPresentDays() {
		return presentDays;
	}

	public void setPresentDays(BigDecimal presentDays) {
		this.presentDays = presentDays;
	}

	public BigDecimal getGrossSalary() {
		return grossSalary;
	}

	public void setGrossSalary(BigDecimal grossSalary) {
		this.grossSalary = grossSalary;
	}

	public BigDecimal getDeductions() {
		return deductions;
	}

	public void setDeductions(BigDecimal deductions) {
		this.deductions = deductions;
	}

	public BigDecimal getNetSalary() {
		return netSalary;
	}

	public void setNetSalary(BigDecimal netSalary) {
		this.netSalary = netSalary;
	}

	public Timestamp getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Timestamp generatedDate) {
		this.generatedDate = generatedDate;
	}

	@Override
	public String toString() {
	    return "Payroll{id=" + id + ", empId=" + empId + ", month='" + month +
	           "', presentDays=" + presentDays + ", grossSalary=" + grossSalary +
	           ", deductions=" + deductions + ", netSalary=" + netSalary + "}";
	}
}