package com.marco.E_wallet.dto;


import java.math.BigDecimal;


public record WalletResponse(
        long walletId,
        String userEmail ,
        BigDecimal balance)
{
}

