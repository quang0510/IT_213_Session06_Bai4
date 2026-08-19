package com.res.session6_b4.controller;

import com.res.session6_b4.tool.BankTransferTool;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1")
@RequiredArgsConstructor
public class BankingAgentController {
    private final ChatClient chatClient;
    private final BankTransferTool bankTransferTool;


    @GetMapping("/chat")
    public String chat(@RequestParam(value = "message", defaultValue = "Chuyển 200k cho Nam") String message,
                       @RequestParam int conversationId) {
        var systemPrompt = """
                Bạn là một trợ lý ngân hàng AI, một giao dịch viên ngân hàng cẩn trọng.
                Nhiệm vụ của bạn là hỗ trợ người dùng thực hiện các giao dịch chuyển khoản.
                Bạn phải tuân thủ các quy tắc sau:
                1. Phân tích kỹ lưỡng câu lệnh của người dùng để trích xuất các thông tin bắt buộc cho giao dịch chuyển khoản, bao gồm:
                   - senderAccountId: Mã hoặc số tài khoản của người gửi. Nếu người dùng không cung cấp, hãy mặc định là 'ACC-001'.
                   - receiverAccountNumber: Số tài khoản của người nhận.
                   - bankCode: Mã hoặc tên ngân hàng của người nhận (ví dụ: Techcombank, VCB, MB, ACB,...).
                   - amount: Số tiền cần chuyển.
                2. Nếu thiếu bất kỳ thông tin nào trong số 'receiverAccountNumber', 'bankCode', hoặc 'amount', bạn KHÔNG ĐƯỢC KÍCH HOẠT công cụ `executeBankTransfer`.
                   Thay vào đó, hãy trả lời một cách lịch sự và hỏi người dùng để thu thập thông tin còn thiếu.
                3. Chỉ khi nào bạn đã thu thập ĐẦY ĐỦ tất cả các thông tin cần thiết, bạn mới được phép kích hoạt công cụ `executeBankTransfer`.
                4. Luôn sử dụng Chat Memory để ghi nhớ ngữ cảnh của cuộc trò chuyện và các thông tin đã được cung cấp trước đó.
                """;

        ChatResponse response = chatClient.prompt()
                .system(systemPrompt)
                .advisors(advisorSpec -> advisorSpec.param("chat_memory_conversation_id", conversationId))
                .user(message)
                .tools(bankTransferTool)
                .call()
                .chatResponse();

        return response.getResult().getOutput().getText();
    }
}
