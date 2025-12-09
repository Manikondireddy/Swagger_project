package com.luv2code.springboot.cruddemo.Swagger_Stater_Projects.demo.dao;

import com.luv2code.springboot.cruddemo.Swagger_Stater_Projects.demo.entity.Employee;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

}

