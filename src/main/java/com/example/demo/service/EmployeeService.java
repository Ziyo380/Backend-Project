package com.example.demo.service;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository){
        this.employeeRepository=employeeRepository;
    }
    public Employee save(Employee employee){
        return employeeRepository.save(employee);
    }
    public Employee findByid(Long id){
        Employee employee=employeeRepository.findById(id).get();
        return employee;
    }
    public List<Employee> findAll(){
        List<Employee> employees=employeeRepository.findAll();
        return employees;
    }
    public List<Employee> findByQueryParam(String name){
        return employeeRepository.findAllByNameLike(name);
    }
    public void delete(Long id){
        employeeRepository.deleteById(id);
    }
}
