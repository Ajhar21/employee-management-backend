package com.bih.employee_management_api.service;

import com.bih.employee_management_api.model.Employee;
import com.bih.employee_management_api.repository.EmployeeRepository;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EntityManager entityManager;

    public EmployeeService(EmployeeRepository employeeRepository,EntityManager entityManager) {
        this.employeeRepository = employeeRepository;
        this.entityManager=entityManager;
    }

    public List<Employee> getAll() {
        return employeeRepository.findAll();
    }

    public Employee getById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    public Employee create(Employee employee) {
        // Get next value from sequence
        Long nextVal = ((Number) entityManager
                .createNativeQuery("SELECT nextval('employee_seq')")
                .getSingleResult()).longValue();

        employee.setId("EMP" + nextVal);
        return employeeRepository.save(employee);
    }

    public Employee update(Long id, Employee updated) {
        Employee existing = getById(id);
        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        existing.setDepartment(updated.getDepartment());
        return employeeRepository.save(existing);
    }

    public void delete(Long id) {
        employeeRepository.deleteById(id);
    }
}

