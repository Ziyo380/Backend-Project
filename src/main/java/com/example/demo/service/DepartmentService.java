package com.example.demo.service;

import com.example.demo.entity.Department;
import com.example.demo.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {
    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository){
        this.departmentRepository=departmentRepository;
    }
    public Department save(Department department){
        return departmentRepository.save(department);
    }
    public List<Department> findAll(){
        return departmentRepository.findAll();
    }
    public Department findById(Long id){
        return departmentRepository.findById(id).orElse(null);
    }
    public void delete(Long id){
        departmentRepository.deleteById(id);
    }

}
