package com.hdfclife.employeemanagement;

import com.hdfclife.employeemanagement.model.Employee;
import com.hdfclife.employeemanagement.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class EmployeeManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeManagementApplication.class, args);
	}

	@Bean
	public CommandLineRunner dataLoader(EmployeeRepository repository) {
		return args -> {
			repository.save(new Employee("Alice", "HR"));


		};
	}
}
