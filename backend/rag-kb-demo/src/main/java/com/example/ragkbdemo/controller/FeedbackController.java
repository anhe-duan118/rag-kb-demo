package com.example.ragkbdemo.controller;

import com.example.ragkbdemo.dto.FeedbackRequest;
import com.example.ragkbdemo.service.FeedbackService;
import com.example.ragkbdemo.vo.SubmitResultVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/feedback")
@RequiredArgsConstructor
public class FeedbackController {

    private final FeedbackService feedbackService;

    @PostMapping
    public SubmitResultVO submit(@Valid @RequestBody FeedbackRequest request) {
        return feedbackService.submit(request);
    }
}
