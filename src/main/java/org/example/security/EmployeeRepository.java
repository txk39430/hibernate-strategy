package org.example.security;


import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<org.example.security.Employee, Long> {
}
