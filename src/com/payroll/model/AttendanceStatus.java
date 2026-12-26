package com.payroll.model;

public enum AttendanceStatus {
    PRESENT,
    ABSENT,
    HALF_DAY,
    LEAVE;

    public static AttendanceStatus fromDb(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return AttendanceStatus.valueOf(value.trim().toUpperCase());
    }
}