package com.bhagavan.Spring_backend.Controller;

import com.bhagavan.Spring_backend.Exception.ResourceNotFoundException;
import com.bhagavan.Spring_backend.Model.Employee;
import com.bhagavan.Spring_backend.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@CrossOrigin(origins = {"http://localhost:3000/"})
@CrossOrigin("*")
@RestController
@RequestMapping("api/v1/employees")
public class EmployeeController {
    @Autowired
    EmployeeRepository empRepo;

    @GetMapping("/")
    public List<Employee> getAllEmployees(){
        return empRepo.findAll();
    }

    @PostMapping("/addEmployee")
    public Employee createEmployee(@RequestBody Employee emp){
        return empRepo.save(emp);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        Employee employee = empRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
        return ResponseEntity.ok(employee);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee updatedemployee){
        Employee employeeDetails = empRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Employee not found with id: " + id));
        employeeDetails.setFirstName(updatedemployee.getFirstName());
        employeeDetails.setLastName(updatedemployee.getLastName());
        employeeDetails.setEmail(updatedemployee.getEmail());
        empRepo.save(employeeDetails);
        return ResponseEntity.ok(employeeDetails);
    }

    @DeleteMapping("/{id}")
    public void deleteEmployee(@PathVariable Long id){
        Employee emp = empRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
        empRepo.delete(emp);
    }
}
