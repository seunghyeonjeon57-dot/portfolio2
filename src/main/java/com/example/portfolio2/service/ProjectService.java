package com.example.portfolio2.service;

import com.example.portfolio2.domain.entity.Project;
import com.example.portfolio2.dto.project.ProjectCreateRequest;
import com.example.portfolio2.dto.project.ProjectResponse;
import com.example.portfolio2.repository.ProjectRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProjectService {
    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository){
        this.projectRepository = projectRepository;
    }

    public ProjectResponse createProject(ProjectCreateRequest request){
        Project p = new Project();
        p.setTitle(request.getTitle());
        p.setDescription(request.getDescription());
        Project saved = projectRepository.save(p);

        ProjectResponse response = new ProjectResponse();
        response.setId(saved.getId());
        response.setTitle(saved.getTitle());
        response.setDescription(saved.getDescription());
        return response;
    }

    public List<ProjectResponse> listAll(){
        return projectRepository.findAll().stream().map(p -> {
            ProjectResponse r = new ProjectResponse();
            r.setId(p.getId());
            r.setTitle(p.getTitle());
            r.setDescription(p.getDescription());
            return r;
        }).collect(Collectors.toList());
    }
}
