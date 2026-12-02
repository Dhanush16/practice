package com.projects.practice;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class EmployeeController {
    private List<Employee> employeeList = new ArrayList<>();

    @PostMapping("/employee")
    public void addEmployee(@RequestBody Employee employee){
        employeeList.add(employee);
    }

    @GetMapping("/employee")
    public List<Employee> getAllEmployees(){
        return employeeList;
    }

    @GetMapping("/employee/{id}")
    public Employee getEmployeeById(@PathVariable int id){
        for(Employee emp:employeeList){
            if(emp.getId() == id){
                return emp;
            }
        }
        return null;
    }

    @PutMapping("/employee/{id}")
    public void updateEmployee(@PathVariable int id, @RequestBody Employee updatEmployee){
        for(Employee emp:employeeList){
            if(emp.getId() == id){
                emp.setDepartment(updatEmployee.getDepartment());
                emp.setName(updatEmployee.getName());
                emp.setSalary(updatEmployee.getSalary());
            }
        }
    }

    @DeleteMapping("/employee/{id}")
    public void deleteEmployee(@PathVariable int id){
        employeeList.removeIf( emp -> emp.getId() == id);
    }
}
