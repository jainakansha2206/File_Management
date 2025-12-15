package com.example.employee_management.service;

import java.util.Date;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.employee_management.dto.EmployeeDto;
import com.example.employee_management.entity.Employee;
import com.example.employee_management.enums.Status;
import com.example.employee_management.repository.EmployeeRepository;

@Service
public class EmployeeService {
	
	@Value("${department.id}")
	private Integer deptId;
	
	private FileStorageService fileStorageService;
	
	@Autowired
	private EmployeeRepository employeeRepository;

	public Employee addEmployeeData(EmployeeDto employeeDto , MultipartFile file) {
		
		String path = fileStorageService.uploadFile(file);
		
		Employee employee = new Employee();
		employee.setStatus(Status.ACTIVE);
		employee.setUpdatedAt(new Date());
		employee.setFilePath(path);
		return employeeRepository.save(employee);
		
	}

	public @Nullable Object getEmployeeById(int id) {
		return null;
	}

	public Resource download(String fileName) {
		return fileStorageService.download(fileName);
	}

}
