package com.example.demo.web.rest;

import com.example.demo.entity.Department;
import com.example.demo.service.DepartmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/department")
public class DepartmentResource {
    private final DepartmentService departmentService;
    public DepartmentResource(DepartmentService departmentService){
        this.departmentService=departmentService;
    }
    @PostMapping
    public ResponseEntity save(Department department){
        Department result=departmentService.save(department);
        return ResponseEntity.ok(result);
    }
    @PutMapping
    public ResponseEntity update(@RequestBody Department department){
        if(department.getId()==null){
            return ResponseEntity.badRequest().build();
        }
        Department result=departmentService.save(department);
        return ResponseEntity.ok(result);
    }
    @GetMapping("/{id}")
    public ResponseEntity getone(@PathVariable Long id){
        Department result=departmentService.findById(id);
        return ResponseEntity.ok(result);
    }
    @GetMapping
    public ResponseEntity getAll(){
        List<Department> departments=departmentService.findAll();
        return ResponseEntity.ok(departments);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id){
        departmentService.delete(id);
        return ResponseEntity.ok("Qator ochrildi");
    }
}
