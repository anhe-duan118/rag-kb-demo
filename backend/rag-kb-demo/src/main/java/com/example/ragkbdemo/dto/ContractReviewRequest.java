package com.example.ragkbdemo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ContractReviewRequest {

    @NotBlank(message = "clauseText must not be blank")
    private String clauseText;
}
