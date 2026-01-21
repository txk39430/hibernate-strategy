package org.example.security;

import org.example.security.Employee;
import org.example.security.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeServiceImpl(EmployeeRepository repo) {
        this.repo = repo;
    }

    @Override
    public Employee create(Employee e) {
        // DO NOT set ID manually
        return repo.save(e);
    }

    @Override
    public Employee update(Long id, Employee e) {
        Employee existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found: " + id));

        existing.setName(e.getName());
        return repo.save(existing);
    }

    @Override
    public Employee get(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found: " + id));
    }

    @Override
    public List<Employee> list() {
        return repo.findAll();
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
