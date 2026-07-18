package com.example.ragkbdemo.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContractRiskVO {

    private String riskType;

    private String riskLevel;

    private String reason;

    private String suggestion;
}
