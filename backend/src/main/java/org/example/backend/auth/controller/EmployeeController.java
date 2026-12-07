
package org.example.backend.auth.controller;

import jakarta.validation.Valid;
import org.example.backend.auth.dto.RegisterUserRequest;
import org.example.backend.auth.dto.UserResponseDTO;
import org.example.backend.auth.entity.UpdateEmployeeRequest;
import org.example.backend.auth.service.EmployeeService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // CREATE EMPLOYEE
    @PostMapping("/addemployee")
    public ResponseEntity<UserResponseDTO> createEmployee(
            @RequestBody RegisterUserRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(employeeService.createEmployee(request));
    }

    // GET ALL EMPLOYEES
    @GetMapping("/getallemployees")
    public ResponseEntity<List<UserResponseDTO>> getAllEmployees() {

        return ResponseEntity.ok(
                employeeService.getAllEmployees()
        );
    }

    // GET EMPLOYEE BY ID
    @GetMapping("/getemployee/{id}")
    public ResponseEntity<UserResponseDTO> getEmployeeById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                employeeService.getEmployeeById(id)
        );
    }


    // PATCH - UPDATE EMPLOYEE
    @PatchMapping("/updateemployee/{id}")
    public ResponseEntity<UserResponseDTO> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody UpdateEmployeeRequest request) {

        return ResponseEntity.ok(
                employeeService.updateEmployee(id, request)
        );
    }


    // DELETE EMPLOYEE
    @DeleteMapping("/deleteemployee/{id}")
    public ResponseEntity<String> deleteEmployee(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                employeeService.deleteEmployee(id)
        );
    }


    // GET ALL DELETED EMPLOYEES
    @GetMapping("/trash")
    public ResponseEntity<List<UserResponseDTO>> getAllDeletedEmployees() {

        return ResponseEntity.ok(
                employeeService.getAllDeletedEmployees());
    }


    // RESTORE EMPLOYEE
    @PatchMapping("/restore/{id}")
    public ResponseEntity<UserResponseDTO> restoreEmployee(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                employeeService.restoreEmployee(id));
    }


    // PERMANENT DELETE
    @DeleteMapping("/permanent-delete/{id}")
    public ResponseEntity<String> permanentDeleteEmployee(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                employeeService.permanentDeleteEmployee(id));
    }

}
