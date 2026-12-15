package mapping.com.Service;

import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;

import mapping.com.Entity.Department;
import mapping.com.Entity.Employee;

public interface DepartmentService {
	
	public void saveDepth(Department department);
	public ResponseEntity<String> CallService(String url,Employee employee,HttpMethod httpMethod);
}
