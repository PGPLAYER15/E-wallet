package com.marco.E_wallet.controller;

import com.marco.E_wallet.dto.FundRequest;
import com.marco.E_wallet.dto.TransferRequest;
import com.marco.E_wallet.service.WalletService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/wallets")
@RequiredArgsConstructor
public class WalletController {

    private final WalletService walletService;

    @PostMapping("/transfer")
    public ResponseEntity<String> transferFunds(@RequestBody TransferRequest request) {
        walletService.transferFunds(
                request.getSourceWalletId(),
                request.getDestinationWalletId(),
                request.getAmount()
        );
        return ResponseEntity.ok("Transfer completed successfully");
    }

    @PostMapping("/deposit")
    public ResponseEntity<String> depositFunds(@RequestBody FundRequest request) {
        walletService.depositFunds(
                request.getWalletId(),
                request.getAmount()
        );
        return ResponseEntity.ok("Deposit completed successfully");
    }

    @PostMapping("/withdraw")
    public ResponseEntity<String> withdrawFunds(@RequestBody FundRequest request) {
        walletService.withdrawFunds(
                request.getWalletId(),
                request.getAmount()
        );
        return ResponseEntity.ok("Withdraw of money completed succesfully");
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllWallets() {
        return ResponseEntity.ok(walletService.getAllWallets());
    }

}
