package com.chandni.learning.EmployeeManagementService.repository;

import com.chandni.learning.EmployeeManagementService.model.Employee;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EmployeeRepository extends CrudRepository<Employee, Integer> {


    // Custom native SQL query
    @Query(value = "SELECT * FROM employee WHERE name LIKE %:keyword%", nativeQuery = true)
    List<Employee> findEmployeeByName(String keyword);

}
