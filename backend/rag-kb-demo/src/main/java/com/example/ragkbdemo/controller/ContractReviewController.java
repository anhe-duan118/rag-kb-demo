package com.example.ragkbdemo.controller;

import com.example.ragkbdemo.dto.ContractReviewRequest;
import com.example.ragkbdemo.service.ContractReviewService;
import com.example.ragkbdemo.vo.ContractReviewVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/contracts")
@RequiredArgsConstructor
public class ContractReviewController {

    private final ContractReviewService contractReviewService;

    @PostMapping("/review")
    public ContractReviewVO review(@Valid @RequestBody ContractReviewRequest request) {
        return contractReviewService.review(request);
    }
}
