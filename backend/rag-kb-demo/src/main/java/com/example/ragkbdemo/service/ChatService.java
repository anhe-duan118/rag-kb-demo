package com.example.ragkbdemo.service;

import com.example.ragkbdemo.dto.ChatAskRequest;
import com.example.ragkbdemo.vo.ChatAnswerVO;
import com.example.ragkbdemo.vo.SourceReferenceVO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ChatService {

    public ChatAnswerVO ask(ChatAskRequest request) {
        String question = request.getQuestion();
        String category = detectCategory(question);

        if ("超出范围".equals(category)) {
            return ChatAnswerVO.builder()
                    .answerId(UUID.randomUUID().toString())
                    .category(category)
                    .summary("该问题暂不属于劳动合同法律助手的支持范围，建议咨询对应领域的专业机构。")
                    .legalBasis(List.of("当前知识库依据不足，系统不提供确定性结论。"))
                    .rightsProtectionSteps(List.of("补充劳动合同、工资、社保、解除等相关事实后重新提问。"))
                    .evidenceChecklist(List.of("劳动合同", "工资流水", "聊天记录", "考勤记录"))
                    .notes(defaultNotes())
                    .sources(List.of())
                    .build();
        }

        return ChatAnswerVO.builder()
                .answerId(UUID.randomUUID().toString())
                .category(category)
                .summary(buildSummary(category))
                .legalBasis(buildLegalBasis(category))
                .rightsProtectionSteps(defaultRightsProtectionSteps())
                .evidenceChecklist(defaultEvidenceChecklist())
                .notes(defaultNotes())
                .sources(buildSources(category))
                .build();
    }

    private String detectCategory(String question) {
        if (containsAny(question, "加班", "加班费")) {
            return "加班工资";
        }
        if (containsAny(question, "试用期", "辞退")) {
            return "试用期";
        }
        if (containsAny(question, "没签", "未签", "劳动合同")) {
            return "未签劳动合同";
        }
        if (containsAny(question, "工资", "拖欠", "离职")) {
            return "工资支付";
        }
        if (containsAny(question, "竞业", "保密")) {
            return "竞业限制";
        }
        if (containsAny(question, "社保", "公积金")) {
            return "社会保险";
        }
        return "超出范围";
    }

    private boolean containsAny(String text, String... keywords) {
        for (String keyword : keywords) {
            if (text != null && text.contains(keyword)) {
                return true;
            }
        }
        return false;
    }

    private String buildSummary(String category) {
        return switch (category) {
            case "加班工资" -> "用人单位安排加班通常应依法支付加班工资，建议先保存加班安排和实际出勤证据。";
            case "试用期" -> "试用期解除劳动合同需要符合法定条件，不能仅以试用期为由任意辞退。";
            case "未签劳动合同" -> "入职后未及时签订书面劳动合同，劳动者可关注二倍工资差额等救济路径。";
            case "工资支付" -> "工资应按约定和法律规定及时足额支付，拖欠工资可通过投诉或仲裁维权。";
            case "竞业限制" -> "竞业限制应关注适用对象、期限、范围和经济补偿，约定不清会带来履行风险。";
            case "社会保险" -> "依法缴纳社会保险是用人单位的重要义务，可向社保或劳动保障部门咨询处理。";
            default -> "建议结合劳动合同文本、履行过程和证据材料进一步判断。";
        };
    }

    private List<String> buildLegalBasis(String category) {
        return switch (category) {
            case "加班工资" -> List.of("《劳动法》关于延长工作时间和加班工资支付的相关规定。");
            case "试用期" -> List.of("《劳动合同法》关于试用期约定和解除劳动合同条件的相关规定。");
            case "未签劳动合同" -> List.of("《劳动合同法》关于订立书面劳动合同和二倍工资责任的相关规定。");
            case "工资支付" -> List.of("《劳动法》《工资支付暂行规定》关于工资支付周期和足额支付的相关规定。");
            case "竞业限制" -> List.of("《劳动合同法》关于竞业限制人员范围、期限和经济补偿的相关规定。");
            case "社会保险" -> List.of("《社会保险法》关于用人单位和劳动者参加社会保险的相关规定。");
            default -> List.of("当前知识库未命中足够依据。");
        };
    }

    private List<String> defaultRightsProtectionSteps() {
        return List.of(
                "先与用人单位沟通，明确诉求并保留沟通记录。",
                "整理劳动合同、工资流水、考勤、聊天记录等证据。",
                "可向劳动保障监察部门投诉，或向劳动争议仲裁委员会申请仲裁。",
                "对仲裁结果不服或情况复杂时，可进一步咨询专业律师。"
        );
    }

    private List<String> defaultEvidenceChecklist() {
        return List.of("劳动合同", "工资流水", "考勤记录", "加班通知或排班表", "聊天记录", "工作成果", "社保缴纳记录");
    }

    private List<String> defaultNotes() {
        return List.of(
                "本系统仅提供法律信息检索和咨询辅助，不构成正式法律意见。",
                "劳动争议存在时效要求，请尽早核对关键日期。",
                "地方政策和个案证据会影响判断，复杂案件建议咨询专业律师。"
        );
    }

    private List<SourceReferenceVO> buildSources(String category) {
        return List.of(new SourceReferenceVO(
                sourceTitle(category),
                sourceArticle(category),
                "https://flk.npc.gov.cn/",
                "示例依据片段：首版使用规则型占位，后续由 RAG 检索结果替换。"
        ));
    }

    private String sourceTitle(String category) {
        if ("社会保险".equals(category)) {
            return "中华人民共和国社会保险法";
        }
        return "中华人民共和国劳动合同法";
    }

    private String sourceArticle(String category) {
        return switch (category) {
            case "未签劳动合同" -> "书面劳动合同与二倍工资相关条款";
            case "试用期" -> "试用期约定与解除相关条款";
            case "竞业限制" -> "竞业限制相关条款";
            default -> "劳动合同履行与劳动者权益保护相关条款";
        };
    }
}
