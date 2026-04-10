package com.marco.E_wallet.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class FundRequest {
    private BigDecimal amount;
    private Long walletId;
}
