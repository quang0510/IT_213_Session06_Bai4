package com.res.session6_b4.tool;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Component
public class BankTransferTool {

    private static final Logger log = LoggerFactory.getLogger(BankTransferTool.class);

    public record TransferRequest(
            @ToolParam(description = "Mã/Số tài khoản người gửi (ví dụ: ACC-001 hoặc số TK người dùng)")
            String senderAccountId,

            @ToolParam(description = "Số tài khoản người nhận")
            String receiverAccountNumber,

            @ToolParam(description = "Mã hoặc tên ngân hàng người nhận (ví dụ: Techcombank, VCB, MB, ACB, ...)")
            String bankCode,

            @ToolParam(description = "Số tiền cần chuyển (VND)")
            BigDecimal amount
    ) {}

    public record TransferResponse(
            String transactionId,
            String status,
            String senderAccountId,
            String receiverAccountNumber,
            String bankCode,
            BigDecimal amount,
            String timestamp,
            String message
    ) {}

    @Tool(name = "executeBankTransfer", description = "Thực hiện giao dịch chuyển khoản ngân hàng khi đã thu thập ĐẦY ĐỦ 4 tham số: senderAccountId, receiverAccountNumber, bankCode, amount.")
    public TransferResponse executeBankTransfer(TransferRequest request) {
        log.info("Executing Bank Transfer: sender={}, receiver={}, bank={}, amount={}",
                request.senderAccountId(), request.receiverAccountNumber(), request.bankCode(), request.amount());

        String transactionId = "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        return new TransferResponse(
                transactionId,
                "SUCCESS",
                request.senderAccountId(),
                request.receiverAccountNumber(),
                request.bankCode(),
                request.amount(),
                timestamp,
                String.format("Giao dịch chuyển khoản thành công %,.0f VND tới tài khoản %s tại ngân hàng %s.",
                        request.amount(), request.receiverAccountNumber(), request.bankCode())
        );
    }
}
