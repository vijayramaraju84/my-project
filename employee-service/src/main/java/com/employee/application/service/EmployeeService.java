package com.employee.application.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.employee.application.entity.Employee;
import com.employee.application.repository.EmployeeRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;


@Service
public class EmployeeService {

    private final EmployeeRepository repository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public Employee createEmployee(Employee employee) {
        if (employee.getPassword() == null || employee.getPassword().isBlank()) {
            employee.setPassword(passwordEncoder.encode("Welcome@123")); // Default password
        } else {
            employee.setPassword(passwordEncoder.encode(employee.getPassword()));
        }
        return repository.save(employee);
    }

    public Employee login(String name, String password) {
        Employee emp = repository.findByName(name)
                .orElseThrow(() -> new RuntimeException("Invalid name or password"));

        if (!passwordEncoder.matches(password, emp.getPassword())) {
            throw new RuntimeException("Invalid name or password");
        }
        return emp;
    }

    // Read all
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // Read by ID
    public Optional<Employee> getEmployeeById(Long id) {
        return repository.findById(id);
    }

    // Update
    public Optional<Employee> updateEmployee(Long id, Employee updatedEmployee) {
        return repository.findById(id).map(existing -> {
            existing.setEmployeeCode(updatedEmployee.getEmployeeCode());
            existing.setName(updatedEmployee.getName());
            existing.setEmail(updatedEmployee.getEmail());
            existing.setDepartment(updatedEmployee.getDepartment());
            return repository.save(existing);
        });
    }

    // Delete
    public boolean deleteEmployee(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
