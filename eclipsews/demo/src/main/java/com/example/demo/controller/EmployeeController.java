package com.example.demo.controller;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.Employee;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
	
//	@Autowired
//	public EmployeeRespository employeeRespository;

	@PostMapping("/create")
	public String createEmployee(@Validated Employee employee) {
		return "created";

	}


	public String updateEmployee(@Validated Employee employee) {
//		Optional<Employee> result = employeeRespository.findById(employee.getId());
//		result.get().setName(employee.getName());
//		employeeRespository.save(result.get());
		return "created";
	}

}
