package com.example.portfolio2.service;

import com.example.portfolio2.domain.entity.Techstack;
import com.example.portfolio2.dto.techstack.TechstackCreateRequest;
import com.example.portfolio2.dto.techstack.TechstackResponse;
import com.example.portfolio2.repository.TechstackRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TechstackService {
    private final TechstackRepository techstackRepository;

    public TechstackService(TechstackRepository techstackRepository){
        this.techstackRepository = techstackRepository;
    }

    public TechstackResponse createTechstack(TechstackCreateRequest request){
        Techstack t = new Techstack();
        t.setName(request.getName());
        Techstack saved = techstackRepository.save(t);

        TechstackResponse response = new TechstackResponse();
        response.setId(saved.getId());
        response.setName(saved.getName());
        return response;
    }

    public List<TechstackResponse> listAll(){
        return techstackRepository.findAll().stream().map(t -> {
            TechstackResponse r = new TechstackResponse();
            r.setId(t.getId());
            r.setName(t.getName());
            return r;
        }).collect(Collectors.toList());
    }
}
