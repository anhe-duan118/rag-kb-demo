package com.example.ragkbdemo.service;

import com.example.ragkbdemo.dto.FeedbackRequest;
import com.example.ragkbdemo.entity.FeedbackRecord;
import com.example.ragkbdemo.vo.SubmitResultVO;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class FeedbackService {

    private final Map<String, FeedbackRecord> feedbackStore = new ConcurrentHashMap<>();

    public SubmitResultVO submit(FeedbackRequest request) {
        String id = UUID.randomUUID().toString();
        feedbackStore.put(id, FeedbackRecord.builder()
                .id(id)
                .answerId(request.getAnswerId())
                .rating(request.getRating())
                .comment(request.getComment())
                .createdAt(LocalDateTime.now())
                .build());
        return new SubmitResultVO(true, id, "feedback submitted");
    }
}
