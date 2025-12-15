package com.example.employee_management.resource;

import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.employee_management.dto.EmployeeDto;
import com.example.employee_management.entity.Employee;
import com.example.employee_management.service.EmployeeService;

@RestController("v1/file")
public class EmployeeController {
	
	@Value("${file.upload-path}")
	private String path;

	
	@Autowired
	private EmployeeService employeeService;
	
	@PostMapping("/upload")
	public ResponseEntity<Employee> upload(
			@Validated @RequestPart("file") MultipartFile file,
			@RequestPart EmployeeDto employeeDto) {
		
		
		Employee employee = employeeService.addEmployeeData(employeeDto,file);
		return ResponseEntity.ok(employee);
		
	}
	
	 @GetMapping("/download/{fileName}")
	    public ResponseEntity<Resource> download(@PathVariable String fileName) {

	        Resource file = employeeService.download(fileName);
	        return ResponseEntity.ok()
	                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileName + "\"")
	                .body(file);
	    }
	
	@GetMapping("/employee/{id}")
	public ResponseEntity<Object> getEmployeeById(@PathVariable int id) {
		return ResponseEntity.ok(employeeService.getEmployeeById(id));
	}
	
}
