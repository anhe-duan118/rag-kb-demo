package com.example.ragkbdemo.vo;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ChatAnswerVO {

    private String answerId;

    private String category;

    private String summary;

    private List<String> legalBasis;

    private List<String> rightsProtectionSteps;

    private List<String> evidenceChecklist;

    private List<String> notes;

    private List<SourceReferenceVO> sources;
}
