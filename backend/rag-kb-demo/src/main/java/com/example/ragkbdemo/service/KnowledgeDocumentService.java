package com.example.ragkbdemo.service;

import com.example.ragkbdemo.dto.KnowledgeDocumentRequest;
import com.example.ragkbdemo.entity.KnowledgeDocument;
import com.example.ragkbdemo.vo.SubmitResultVO;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class KnowledgeDocumentService {

    private final Map<String, KnowledgeDocument> documentStore = new ConcurrentHashMap<>();

    public SubmitResultVO create(KnowledgeDocumentRequest request) {
        String id = UUID.randomUUID().toString();
        documentStore.put(id, KnowledgeDocument.builder()
                .id(id)
                .title(request.getTitle())
                .source(request.getSource())
                .documentType(request.getDocumentType())
                .content(request.getContent())
                .status("ENABLED")
                .createdAt(LocalDateTime.now())
                .build());
        return new SubmitResultVO(true, id, "document accepted for indexing");
    }
}
