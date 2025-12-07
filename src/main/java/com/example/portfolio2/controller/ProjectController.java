package com.example.portfolio2.controller;

import com.example.portfolio2.dto.project.ProjectCreateRequest;
import com.example.portfolio2.dto.project.ProjectResponse;
import com.example.portfolio2.service.ProjectService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService){
        this.projectService = projectService;
    }

    // 프로젝트 목록 페이지
    @GetMapping
    public String list(Model model){
        List<ProjectResponse> projects = projectService.listAll();
        model.addAttribute("projects", projects);
        return "project/list";   // templates/project/list.html
    }

    // 프로젝트 생성 폼
    @GetMapping("/create")
    public String createForm(){
        return "project/create"; // templates/project/create.html
    }

    // 프로젝트 생성 처리
    @PostMapping("/create")
    public String create(ProjectCreateRequest request){
        projectService.createProject(request);
        return "redirect:/projects";
    }
}

