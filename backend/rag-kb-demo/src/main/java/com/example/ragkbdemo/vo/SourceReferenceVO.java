package com.example.ragkbdemo.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SourceReferenceVO {

    private String title;

    private String article;

    private String sourceUrl;

    private String snippet;
}
