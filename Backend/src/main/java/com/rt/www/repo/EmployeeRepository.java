package com.rt.www.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rt.www.entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long>
{
}
