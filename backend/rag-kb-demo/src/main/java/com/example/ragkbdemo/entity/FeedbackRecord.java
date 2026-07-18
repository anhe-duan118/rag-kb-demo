package com.example.ragkbdemo.entity;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class FeedbackRecord {

    private String id;

    private String answerId;

    private String rating;

    private String comment;

    private LocalDateTime createdAt;
}
