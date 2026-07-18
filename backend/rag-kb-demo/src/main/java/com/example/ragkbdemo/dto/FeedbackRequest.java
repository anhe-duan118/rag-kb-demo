package com.example.ragkbdemo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class FeedbackRequest {

    @NotBlank(message = "answerId must not be blank")
    private String answerId;

    @NotBlank(message = "rating must not be blank")
    private String rating;

    private String comment;
}
