package com.estore.service;

import com.estore.model.Employee;

/**
 *
 * @author Jeevan
 */
public interface EmployeeService {

	public Employee saveEmployee(Employee employee);
	
	public Employee getEmployee(Integer id);


}
