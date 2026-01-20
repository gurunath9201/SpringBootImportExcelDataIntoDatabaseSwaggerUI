package com.fullstack.controller;

import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fullstack.model.Employee;
import com.fullstack.service.EmployeeServiceImpl;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeServiceImpl employeeService;

    @PostMapping(value = "/upload", consumes = "multipart/form-data")
    public ResponseEntity<String> saveFileData(
            @RequestParam("file") MultipartFile file)
            throws EncryptedDocumentException, IOException {

        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("Please upload an Excel file");
        }

        employeeService.saveFileData(file.getInputStream());
        return ResponseEntity.ok("Excel File Data Saved into Database");
    }

    @GetMapping("/read-data")
    public ResponseEntity<List<Employee>> findAll() {
        return ResponseEntity.ok(employeeService.findAll());
    }
}
