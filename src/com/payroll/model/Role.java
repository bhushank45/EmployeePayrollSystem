package com.payroll.model;

public enum Role {
    ADMIN,
    EMPLOYEE;

    public static Role fromDb(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return Role.valueOf(value.trim().toUpperCase());
    }
}