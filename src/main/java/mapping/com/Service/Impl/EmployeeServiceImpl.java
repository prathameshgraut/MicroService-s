package mapping.com.Service.Impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mapping.com.Entity.Employee;
import mapping.com.Repo.EmployeeRepo;
import mapping.com.Service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService{
	
	@Autowired
	EmployeeRepo employeeRepo;

	@Override
	public void saveEmp(Employee employee) {
		employeeRepo.save(employee);
	}

	@Override
	public List<Employee> getAllEmp() {
		List<Employee> listOfEmp= employeeRepo.findAll();
		return listOfEmp;
	}	
}
