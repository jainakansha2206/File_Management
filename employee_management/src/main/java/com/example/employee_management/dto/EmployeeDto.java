package com.example.employee_management.dto;
import com.example.employee_management.enums.Status;

public record EmployeeDto(String name, String address ,Status status,String uploadFilePath) {
}
