package com.marco.E_wallet.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class TransferRequest {
    private Long sourceWalletId;
    private Long destinationWalletId;
    private BigDecimal amount;

}
