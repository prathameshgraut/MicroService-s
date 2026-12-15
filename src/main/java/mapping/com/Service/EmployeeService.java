package mapping.com.Service;

import java.util.List;

import mapping.com.Entity.Employee;

public interface EmployeeService {
	
	void saveEmp(Employee employee);
	
	List<Employee> getAllEmp();
	
}
