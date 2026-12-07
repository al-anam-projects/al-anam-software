
package org.example.backend.auth.service;

import org.example.backend.auth.dto.RegisterUserRequest;
import org.example.backend.auth.dto.UserResponseDTO;
import org.example.backend.auth.entity.Role;
import org.example.backend.auth.entity.UpdateEmployeeRequest;
import org.example.backend.auth.entity.Users;
import org.example.backend.auth.repo.UserRepo;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EmployeeService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    public EmployeeService(UserRepo userRepo,
                           PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    // Map entity to response DTO
    private UserResponseDTO mapToResponse(Users user) {

        UserResponseDTO dto = new UserResponseDTO();

        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setPhone(user.getPhone());
        dto.setRole(user.getRole());
        dto.setStatus(user.isStatus());
        dto.setCreatedAt(user.getCreatedAt());
        dto.setUpdatedAt(user.getUpdatedAt());
        dto.setDeletedAt(user.getDeletedAt());

        // Never return password or password hash

        return dto;
    }

    // CREATE EMPLOYEE
    public UserResponseDTO createEmployee(
            RegisterUserRequest request) {

        Users user = new Users();

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());

        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        user.setRole(request.getRole());
        user.setStatus(true);

        Users savedUser = userRepo.save(user);

        return mapToResponse(savedUser);
    }

    // GET ALL EMPLOYEES
    public List<UserResponseDTO> getAllEmployees() {

        return userRepo.findAll()
                .stream()
                .filter(user ->
                        user.getDeletedAt() == null &&
                                user.getRole() == Role.EMPLOYEE &&
                                user.isStatus())
                .map(this::mapToResponse)
                .toList();
    }

    // GET EMPLOYEE BY ID
    public UserResponseDTO getEmployeeById(Long id) {

        Users user = userRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found with ID: " + id)
                );

        if (user.getDeletedAt() != null ||
                !user.getRole().name().equals("EMPLOYEE")) {
            throw new RuntimeException("Employee not found");
        }

        return mapToResponse(user);
    }


    // PATCH - UPDATE EMPLOYEE
    @Transactional
    public UserResponseDTO updateEmployee(
            Long id,
            UpdateEmployeeRequest request) {

        Users user = userRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found")
                );

        if (user.getDeletedAt() != null ||
                user.getRole() != Role.EMPLOYEE) {

            throw new RuntimeException("Employee not found");
        }

        // Update username only if provided
        if (request.getUsername() != null) {
            user.setUsername(request.getUsername());
        }

        // Update email only if provided
        if (request.getEmail() != null) {
            user.setEmail(request.getEmail());
        }

        // Update phone only if provided
        if (request.getPhone() != null) {
            user.setPhone(request.getPhone());
        }

        // Update employee status
        if (request.getStatus() != null) {
            user.setStatus(request.getStatus());
        }

        // Update password only if provided
        if (request.getPassword() != null &&
                !request.getPassword().isBlank()) {

            user.setPassword(
                    passwordEncoder.encode(request.getPassword())
            );
        }

        user.setUpdatedAt(LocalDateTime.now());

        return mapToResponse(userRepo.save(user));
    }


    // DELETE EMPLOYEE (SOFT DELETE)
    @Transactional
    public String deleteEmployee(Long id) {

        Users user = userRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found")
                );

        if (user.getDeletedAt() != null ||
                !user.getRole().name().equals("EMPLOYEE")) {
            throw new RuntimeException("Employee not found");
        }

        user.setDeletedAt(LocalDateTime.now());
        user.setStatus(false);

        userRepo.save(user);

        return "Employee deleted successfully";
    }



    // GET ALL DELETED EMPLOYEES
    public List<UserResponseDTO> getAllDeletedEmployees() {

        return userRepo.findAll()
                .stream()
                .filter(user ->
                        user.getDeletedAt() != null &&
                                user.getRole() == Role.EMPLOYEE)
                .map(this::mapToResponse)
                .toList();
    }


    // RESTORE EMPLOYEE
    @Transactional
    public UserResponseDTO restoreEmployee(Long id) {

        Users user = userRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found"));

        if (user.getDeletedAt() == null ||
                user.getRole() != Role.EMPLOYEE) {

            throw new RuntimeException("Deleted employee not found");
        }

        user.setDeletedAt(null);
        user.setStatus(true);
        user.setUpdatedAt(LocalDateTime.now());

        return mapToResponse(userRepo.save(user));
    }


    // PERMANENT DELETE EMPLOYEE
    @Transactional
    public String permanentDeleteEmployee(Long id) {

        Users user = userRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found"));

        if (user.getDeletedAt() == null ||
                user.getRole() != Role.EMPLOYEE) {

            throw new RuntimeException(
                    "Employee not found in trash");
        }

        userRepo.delete(user);

        return "Employee permanently deleted";
    }




}
