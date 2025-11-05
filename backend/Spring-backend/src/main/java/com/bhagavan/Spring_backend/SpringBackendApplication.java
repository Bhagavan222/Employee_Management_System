package com.bhagavan.Spring_backend;

import com.bhagavan.Spring_backend.Model.Employee;
import com.bhagavan.Spring_backend.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBackendApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SpringBackendApplication.class, args);
	}
    @Autowired
    EmployeeRepository empRepo;
    @Override
    public void run(String... args) throws Exception {
//        Employee emp = new Employee();
//        emp.setFirstName("Bhagavan");
//        emp.setLastName("Chinta");
//        emp.setEmail("bhagavan@gmail.com");
//        empRepo.save(emp);
//
//        Employee emp1 = new Employee();
//        emp1.setFirstName("Srikanth");
//        emp1.setLastName("Chinta");
//        emp1.setEmail("srikanth@gmail.com");
//        empRepo.save(emp1);
    }

}
