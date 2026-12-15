package mapping.com.Service.Impl;

import org.springframework.http.HttpHeaders;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import jakarta.persistence.Entity;
import mapping.com.Entity.Department;
import mapping.com.Entity.Employee;
import mapping.com.Repo.DepartmentRepo;
import mapping.com.Service.DepartmentService;

@Service
public class DepartmentServiceImpl implements DepartmentService {

	@Autowired
	DepartmentRepo departmentRepo;

	@Override
	public void saveDepth(Department department) {
		// TODO Auto-generated method stub

		departmentRepo.save(department);

	}

	
	
	//Microservice Working To Handled HttpMethod By Using RestTemplate 
	@Override
	public ResponseEntity<String> CallService(String url, Employee employee, HttpMethod httpMethod) {
		RestTemplate restTemplate = new RestTemplate();

		HttpHeaders header = new HttpHeaders();
		header.setContentType(MediaType.APPLICATION_JSON);

		HttpEntity<Employee> entity = new HttpEntity<>(employee, header);
		ResponseEntity<String> restTemplateForEmployee = restTemplate.exchange(url, httpMethod, entity, String.class);
		return restTemplateForEmployee;

	}

}
