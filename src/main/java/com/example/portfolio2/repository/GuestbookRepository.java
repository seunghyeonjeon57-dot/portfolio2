package com.example.portfolio2.repository;

import com.example.portfolio2.domain.entity.Guestbook;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuestbookRepository extends JpaRepository<Guestbook, Long> { }
