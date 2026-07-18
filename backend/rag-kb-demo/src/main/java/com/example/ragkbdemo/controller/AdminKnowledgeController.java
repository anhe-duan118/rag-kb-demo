package com.example.ragkbdemo.controller;

import com.example.ragkbdemo.dto.KnowledgeDocumentRequest;
import com.example.ragkbdemo.service.KnowledgeDocumentService;
import com.example.ragkbdemo.vo.SubmitResultVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/documents")
@RequiredArgsConstructor
public class AdminKnowledgeController {

    private final KnowledgeDocumentService knowledgeDocumentService;

    @PostMapping
    public SubmitResultVO create(@Valid @RequestBody KnowledgeDocumentRequest request) {
        return knowledgeDocumentService.create(request);
    }
}
