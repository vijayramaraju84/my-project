package com.employee.application.controller;

import com.employee.application.entity.Employee;
import com.employee.application.repository.EmployeeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final EmployeeRepository repository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(EmployeeRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestParam String name, @RequestParam String password) {
        Optional<Employee> employeeOpt = repository.findByName(name);

        if (employeeOpt.isPresent() && passwordEncoder.matches(password, employeeOpt.get().getPassword())) {
            return ResponseEntity.ok(employeeOpt.get());
        }

        Employee employee = employeeOpt.get();

        // If password is empty in DB, assign default
        String storedPassword = (employee.getPassword() == null || employee.getPassword().isEmpty())
                ? "welcome123"
                : employee.getPassword();

        if (!storedPassword.equals(password)) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }

        // Build response
        Map<String, Object> response = new HashMap<>();
        response.put("id", employee.getId());
        response.put("name", employee.getName());
        response.put("role", employee.getRole()); // Assuming "ADMIN" or "EMPLOYEE"

        return ResponseEntity.ok(response);
    }
}
