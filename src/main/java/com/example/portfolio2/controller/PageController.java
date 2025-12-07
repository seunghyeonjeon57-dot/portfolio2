package com.example.portfolio2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    // === 프로젝트 상세 페이지 ===
    @GetMapping("/detail/project")
    public String detailProject(Model model) {
        model.addAttribute("title", "포트폴리오 웹사이트 개발 프로젝트");
        model.addAttribute("desc",
                "Spring 기반의 포트폴리오 웹사이트 개발 프로젝트입니다. "
                        + "회원 로그인, 프로젝트 소개, 방명록 작성 기능을 제공합니다.");
        return "detail-project";
    }

    // === 기술스택 상세 페이지 ===
    @GetMapping("/detail/techstack")
    public String detailTechstack(Model model) {
        model.addAttribute("title", "기술 스택");
        model.addAttribute("desc",
                "백엔드 중심의 웹 개발을 위해 다음 기술들을 사용하고 경험했습니다.");
        return "detail-techstack";
    }

    // === About Me 상세 페이지 ===
    @GetMapping("/detail/about")
    public String detailAbout(Model model) {
        model.addAttribute("title", "About Me");
        model.addAttribute("desc",
                "백엔드 개발자 전승현입니다. 실전형 프로젝트를 통해 지속적으로 성장중입니다.");
        return "detail-about";
    }

    // ⭐ 방명록 매핑 제거 (GuestbookController가 처리)
}
