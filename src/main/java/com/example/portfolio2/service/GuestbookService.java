package com.example.portfolio2.service;

import com.example.portfolio2.domain.entity.Guestbook;
import com.example.portfolio2.dto.guestbook.GuestbookCreateRequest;
import com.example.portfolio2.dto.guestbook.GuestbookResponse;
import com.example.portfolio2.repository.GuestbookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime; // ⬅️ 임포트 추가
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class GuestbookService {
    private final GuestbookRepository guestbookRepository;

    public GuestbookService(GuestbookRepository guestbookRepository) {
        this.guestbookRepository = guestbookRepository;
    }

    public GuestbookResponse createEntry(GuestbookCreateRequest request){
        Guestbook g = new Guestbook();
        g.setAuthor(request.getAuthor());
        g.setContent(request.getContent());

        Guestbook saved = guestbookRepository.save(g);

        GuestbookResponse response = new GuestbookResponse();
        response.setId(saved.getId());
        response.setAuthor(saved.getAuthor());
        response.setContent(saved.getContent());

        // 🚨🚨🚨 DTO 변환 시점 방어 (Null 체크) 🚨🚨🚨
        // DB에서 null이 넘어오면 현재 시간으로 강제 설정하여 템플릿 오류 방지
        LocalDateTime finalCreatedAt = saved.getCreatedAt();
        if (finalCreatedAt == null) {
            finalCreatedAt = LocalDateTime.now();
        }
        response.setCreatedAt(finalCreatedAt);

        return response;
    }

    @Transactional(readOnly = true)
    public List<GuestbookResponse> listAll() {
        return guestbookRepository.findAll().stream().map(g -> {
            GuestbookResponse r = new GuestbookResponse();
            r.setId(g.getId());
            r.setAuthor(g.getAuthor());
            r.setContent(g.getContent());

            // 🚨🚨🚨 DTO 변환 시점 방어 (스트림 내부에서도 Null 체크) 🚨🚨🚨
            LocalDateTime finalCreatedAt = g.getCreatedAt();
            if (finalCreatedAt == null) {
                finalCreatedAt = LocalDateTime.now();
            }
            r.setCreatedAt(finalCreatedAt);

            return r;
        }).collect(Collectors.toList());
    }
}