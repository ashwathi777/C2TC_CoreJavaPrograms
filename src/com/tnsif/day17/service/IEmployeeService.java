//program to define interface for CRUD operation
package com.tnsif.day17.service;

import java.sql.SQLException;
import java.util.List;

import com.tnsif.day17.exen.Employee;

public interface IEmployeeService {
	
	List getAllEmployees() throws SQLException;
	Employee getEmployeeById(int empId) throws SQLException;
	void addEmployee(Employee e)throws SQLException;
	boolean deleteEmployee(int empId) throws SQLException;
	boolean updateEmployee(int empId, Employee e) throws SQLException;
	
}