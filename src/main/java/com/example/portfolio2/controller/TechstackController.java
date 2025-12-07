package com.example.portfolio2.controller;

import com.example.portfolio2.dto.techstack.TechstackCreateRequest;
import com.example.portfolio2.dto.techstack.TechstackResponse;
import com.example.portfolio2.service.TechstackService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/techstacks")
public class TechstackController {
    private final TechstackService techstackService;

    public TechstackController(TechstackService techstackService){
        this.techstackService = techstackService;
    }

    @GetMapping
    public String list(Model model){
        List<TechstackResponse> techs = techstackService.listAll();
        model.addAttribute("techs", techs);
        return "techstack/list";
    }

    @GetMapping("/create")
    public String createForm(){ return "techstack/create"; }

    @PostMapping("/create")
    public String create(TechstackCreateRequest request){
        techstackService.createTechstack(request);
        return "redirect:/techstacks";
    }
}

