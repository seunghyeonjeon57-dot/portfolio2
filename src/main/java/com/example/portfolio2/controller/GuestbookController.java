package com.example.portfolio2.controller;

import com.example.portfolio2.dto.guestbook.GuestbookCreateRequest;
import com.example.portfolio2.dto.guestbook.GuestbookResponse;
import com.example.portfolio2.service.GuestbookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class GuestbookController {

    private final GuestbookService guestbookService;

    public GuestbookController(GuestbookService guestbookService) {
        this.guestbookService = guestbookService;
    }

    // 방명록 전체 페이지 (GET)
    @GetMapping("/guestbook")
    public String guestbookPage(Model model) {
        List<GuestbookResponse> entries = guestbookService.listAll();

        // 🚨🚨🚨 이전 임시 로직 제거 (엔티티의 @PrePersist를 신뢰합니다) 🚨🚨🚨
        // entries.forEach(e -> {
        //     if (e.getCreatedAt() == null) {
        //         e.setCreatedAt(LocalDateTime.now());
        //     }
        // });

        model.addAttribute("entries", entries);
        model.addAttribute("request", new GuestbookCreateRequest());
        return "detail-guestbook"; // templates/detail-guestbook.html
    }

    // 방명록 작성 처리 (POST)
    @PostMapping("/guestbook/write")
    public String writeSubmit(@ModelAttribute("request") GuestbookCreateRequest request) {
        guestbookService.createEntry(request);
        return "redirect:/guestbook";
    }
}