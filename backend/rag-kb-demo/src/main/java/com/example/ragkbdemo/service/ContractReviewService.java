package com.example.ragkbdemo.service;

import com.example.ragkbdemo.dto.ContractReviewRequest;
import com.example.ragkbdemo.vo.ContractReviewVO;
import com.example.ragkbdemo.vo.ContractRiskVO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ContractReviewService {

    public ContractReviewVO review(ContractReviewRequest request) {
        String text = request.getClauseText();
        List<ContractRiskVO> risks = new ArrayList<>();

        if (containsAny(text, "试用期一年", "试用期12个月", "试用期工资为正式工资的百分之五十", "试用期工资50%")) {
            risks.add(new ContractRiskVO(
                    "试用期",
                    "HIGH",
                    "试用期期限或试用期工资约定可能明显偏离法定要求。",
                    "建议明确合同期限、试用期期限和试用期工资标准，并确保不低于法定下限。"
            ));
        }
        if (containsAny(text, "自愿加班", "不支付加班费", "加班费包含在工资中")) {
            risks.add(new ContractRiskVO(
                    "工资工时",
                    "MEDIUM",
                    "加班工资约定过于笼统，可能影响劳动者依法主张加班费。",
                    "建议单独列明工时制度、加班审批方式和加班工资计算规则。"
            ));
        }
        if (containsAny(text, "公司可随时解除", "无条件解除", "违约金")) {
            risks.add(new ContractRiskVO(
                    "解除终止",
                    "MEDIUM",
                    "单方解除条件过宽或违约金约定可能存在合规风险。",
                    "建议按法定解除情形重写，并避免对普通劳动者设置不合理违约金。"
            ));
        }
        if (containsAny(text, "竞业", "保密")) {
            risks.add(new ContractRiskVO(
                    "保密竞业",
                    "MEDIUM",
                    "竞业限制需要明确对象、范围、期限和经济补偿。",
                    "建议补充竞业限制适用岗位、地域范围、期限和补偿标准。"
            ));
        }

        return ContractReviewVO.builder()
                .overallRiskLevel(resolveOverallRisk(risks))
                .risks(risks)
                .disclaimer("合同审查结果为辅助提示，不替代律师对完整合同和事实背景的审查。")
                .build();
    }

    private boolean containsAny(String text, String... keywords) {
        for (String keyword : keywords) {
            if (text != null && text.contains(keyword)) {
                return true;
            }
        }
        return false;
    }

    private String resolveOverallRisk(List<ContractRiskVO> risks) {
        if (risks.stream().anyMatch(risk -> "HIGH".equals(risk.getRiskLevel()))) {
            return "HIGH";
        }
        if (!risks.isEmpty()) {
            return "MEDIUM";
        }
        return "LOW";
    }
}
