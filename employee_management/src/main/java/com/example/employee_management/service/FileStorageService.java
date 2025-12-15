package com.example.employee_management.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
@Service
public class FileStorageService {

	Path root = Paths.get("uploads");

	public Resource download(String fileName) {

		Path path = root.resolve(fileName);
		try {
			Resource resource = new UrlResource(path.toUri());
			if (resource.exists())
				return resource;
		} catch (Exception e) {
		}

		throw new RuntimeException("File Not Found");

	}

	public String uploadFile(MultipartFile file) {
		try {
			String fileName = file.getOriginalFilename();
			Path path = root.resolve(fileName);

			Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
			return path.toString();
		} catch (IOException e) {
			throw new RuntimeException("Could not save file!");
		}

		
	}

}
