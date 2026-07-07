package com.challenge.api.service;

import com.challenge.api.dto.EmployeeRequest;
import com.challenge.api.exception.EmployeeNotFoundException;
import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
import org.springframework.stereotype.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeServiceImpl.class);

    private final List<Employee> employees = new ArrayList<>();

    public EmployeeServiceImpl() {
        initialiseMockEmployees();
    }

    private void initialiseMockEmployees() {
        Employee employee1 = new EmployeeImpl();
        employee1.setUuid(UUID.randomUUID());
        employee1.setFirstName("Alice");
        employee1.setLastName("Smith");
        employee1.setFullName("Alice Smith");
        employee1.setJobTitle("Software Engineer");
        employee1.setSalary(120000);
        employee1.setAge(28);
        employee1.setEmail("alice.smith@example.com");
        employee1.setContractHireDate(Instant.now());
        employee1.setContractTerminationDate(null);

        employees.add(employee1);

        Employee employee2 = new EmployeeImpl();
        employee2.setUuid(UUID.randomUUID());
        employee2.setFirstName("Jane");
        employee2.setLastName("Watson");
        employee2.setFullName("Jane Watson");
        employee2.setJobTitle("DevOps Engineer");
        employee2.setSalary(135000);
        employee2.setAge(47);
        employee2.setEmail("jane.watson@example.com");
        employee2.setContractHireDate(Instant.now());
        employee2.setContractTerminationDate(null);

        employees.add(employee2);

        Employee employee3 = new EmployeeImpl();
        employee3.setUuid(UUID.randomUUID());
        employee3.setFirstName("Rahul");
        employee3.setLastName("Sharma");
        employee3.setFullName("Rahul Sharma");
        employee3.setJobTitle("Product Manager");
        employee3.setSalary(145000);
        employee3.setAge(39);
        employee3.setEmail("rahul.sharma@example.com");
        employee3.setContractHireDate(Instant.now());
        employee3.setContractTerminationDate(null);

        employees.add(employee3);
    }

    @Override
    public List<Employee> getAllEmployees() {
        logger.info("Fetching all employees. Total employees: {}", employees.size());
        return employees;
    }

    @Override
    public Employee getEmployeeByUuid(UUID uuid) {
        for (Employee employee : employees) {
            if (employee.getUuid().equals(uuid)) {
                logger.info("Employee found with UUID: {}", uuid);
                return employee;
            }
        }
        logger.error("Employee not found with UUID: {}", uuid);
        throw new EmployeeNotFoundException("Employee not found with UUID: " + uuid);
    }

    @Override
    public Employee createEmployee(EmployeeRequest requestBody) {
        Employee newEmployee = new EmployeeImpl();

        newEmployee.setUuid(UUID.randomUUID());

        newEmployee.setFirstName(requestBody.getFirstName());
        newEmployee.setLastName(requestBody.getLastName());
        newEmployee.setFullName(requestBody.getFirstName() + " " + requestBody.getLastName());

        newEmployee.setSalary(requestBody.getSalary());
        newEmployee.setAge(requestBody.getAge());
        newEmployee.setJobTitle(requestBody.getJobTitle());
        newEmployee.setEmail(requestBody.getEmail());

        newEmployee.setContractHireDate(Instant.now());
        newEmployee.setContractTerminationDate(null);

        employees.add(newEmployee);
        logger.info("Created employee with UUID: {}", newEmployee.getUuid());

        return newEmployee;
    }
}
