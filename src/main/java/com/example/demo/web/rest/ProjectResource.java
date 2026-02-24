package com.example.demo.web.rest;

import com.example.demo.entity.Project;
import com.example.demo.service.ProjectService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.text.ParsePosition;
import java.util.List;

@RestController
@RequestMapping("/api/project")
public class ProjectResource {
    private final ProjectService projectService;
    public ProjectResource(ProjectService projectService){
        this.projectService=projectService;
    }
    @PostMapping
    public ResponseEntity save(Project project){
        Project result= projectService.save(project);
        return ResponseEntity.ok(result);
    }
    @PutMapping
    public ResponseEntity update(@RequestBody Project project){
        if(project.getId()==null){
            return ResponseEntity.badRequest().build();
        }
        Project result=projectService.save(project);
        return ResponseEntity.ok(result);
    }
    @GetMapping("/{id}")
    public ResponseEntity getone(@PathVariable Long id){
        Project result=projectService.findById(id);
        return ResponseEntity.ok(result);
    }
    @GetMapping
    public ResponseEntity getAll(){
        List<Project> projects=projectService.findAll();
        return ResponseEntity.ok(projects);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id){
        projectService.delete(id);
        return ResponseEntity.ok("Qator Ochirildi");
    }
}
