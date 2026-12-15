package mapping.com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import mapping.com.Entity.Employee;
import mapping.com.Service.EmployeeService;

@RestController
@RequestMapping("/emp/service")
public class EmployeeController {

	@Autowired
	EmployeeService empService;

	@PostMapping
	public ResponseEntity<String> saveEmp(@RequestBody Employee employee) {

		empService.saveEmp(employee);
		return new ResponseEntity<>("Saved Employee Successfully....!", HttpStatus.CREATED);
	}

	@GetMapping
	public ResponseEntity<Employee> getEmployee() {
		return new ResponseEntity(empService.getAllEmp(),HttpStatus.OK);
	}
}