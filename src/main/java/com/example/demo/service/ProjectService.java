package com.example.demo.service;

import com.example.demo.entity.Project;
import com.example.demo.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {
    private final ProjectRepository projectRepository;
    public ProjectService(ProjectRepository projectRepository){
        this.projectRepository=projectRepository;
    }
    public Project save(Project project){
        return projectRepository.save(project);
    }
    public List<Project> findAll(){
        return projectRepository.findAll();
    }
    public Project findById(Long id){
        return projectRepository.findById(id).orElse(null);
    }
    public void delete(Long id){
        projectRepository.deleteById(id);
    }
}
