package com.example.ragkbdemo.vo;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ContractReviewVO {

    private String overallRiskLevel;

    private List<ContractRiskVO> risks;

    private String disclaimer;
}
