package mapping.com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import mapping.com.Entity.Department;
import mapping.com.Entity.Employee;
import mapping.com.Service.DepartmentService;

@RestController
@RequestMapping("/Depth/Service")
public class DepartmentController {

	
	@Autowired
	DepartmentService departmentService;
	
	@PostMapping
	ResponseEntity saveDepth(@RequestBody Department department) {
		departmentService.saveDepth(department);
		return new ResponseEntity("Added Department Succesfully....!",HttpStatus.CREATED);
	}
	
	
	@RequestMapping("microservice")
	ResponseEntity callService(@RequestBody Employee employee,@RequestParam HttpMethod httpMethod,@RequestParam String url) {
		return new ResponseEntity( departmentService.CallService(url,employee, httpMethod),HttpStatus.OK);
	}
}
