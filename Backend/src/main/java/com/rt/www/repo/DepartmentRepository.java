package com.rt.www.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rt.www.entity.Department;

@Repository
public interface DepartmentRepository  extends JpaRepository<Department, Long>
{
}
