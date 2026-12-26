package com.payroll.model;

import java.time.LocalDate;

public class Attendance {
	private int id;
	private int empId;
	private LocalDate attDate;
	private AttendanceStatus status;

	public Attendance() {
	}

	public Attendance(int id, int empId, LocalDate attDate, AttendanceStatus status) {
		this.id = id;
		this.empId = empId;
		this.attDate = attDate;
		this.status = status;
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

	public LocalDate getAttDate() {
		return attDate;
	}

	public void setAttDate(LocalDate attDate) {
		this.attDate = attDate;
	}

	public AttendanceStatus getStatus() {
		return status;
	}

	public void setStatus(AttendanceStatus status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Attendance{id=" + id + ", empId=" + empId + ", attDate=" + attDate + ", status=" + status + "}";
	}
}