package com.example.portfolio2.repository;

import com.example.portfolio2.domain.entity.Techstack;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TechstackRepository extends JpaRepository<Techstack, Long> { }
