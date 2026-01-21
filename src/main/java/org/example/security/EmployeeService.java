package org.example.security;

import org.example.security.Employee;

import java.util.List;

public interface EmployeeService {
    Employee create(Employee e);
    Employee update(Long id, Employee e);
    Employee get(Long id);
    List<Employee> list();
    void delete(Long id);
}
