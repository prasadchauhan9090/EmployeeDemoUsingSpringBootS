package com.in.demo.repository;




import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.in.demo.model.Employee;

@Repository
public interface EmployeRepository extends JpaRepository<Employee, Integer> {



}
