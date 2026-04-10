package com.marco.E_wallet.service;

import com.marco.E_wallet.dto.WalletResponse;
import com.marco.E_wallet.exception.InsufficientFundsException;
import com.marco.E_wallet.exception.ResourceNotFoundException;
import com.marco.E_wallet.model.Transaction;
import com.marco.E_wallet.model.Wallet;
import com.marco.E_wallet.repository.TransactionRepository;
import com.marco.E_wallet.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WalletService {

    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;

    public List<WalletResponse> getAllWallets() {
        List<Wallet> wallets = walletRepository.findAllWithUser();

        return wallets.stream().map(wallet -> new WalletResponse(
                wallet.getId(),
                wallet.getUser().getEmail(),
                wallet.getBalance()
        )).toList();
    }

    @Transactional
    public void transferFunds(Long sourceWalletId , Long destinationWalletId , BigDecimal amount) {

        if(amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Transfer amount must be greater than zero");
        }

        Wallet sourceWallet = walletRepository.findById(sourceWalletId)
                .orElseThrow(()-> new RuntimeException("Source wallet not found"));

        Wallet destinationWallet = walletRepository.findById(destinationWalletId)
                .orElseThrow(()-> new RuntimeException("destination wallet not found"));

        if( amount.compareTo(sourceWallet.getBalance()) > 0 ) {
            throw new InsufficientFundsException("You must have enough money");
        }

        sourceWallet.setBalance(sourceWallet.getBalance().subtract(amount));
        destinationWallet.setBalance(destinationWallet.getBalance().add(amount));

        walletRepository.save(sourceWallet);
        walletRepository.save(destinationWallet);

        Transaction transaction = new Transaction();
        transaction.setSourceWallet(sourceWallet);
        transaction.setDestinationWallet(destinationWallet);
        transaction.setAmount(amount);
        transaction.setType("TRANSFER");
        transactionRepository.save(transaction);

    }

    @Transactional
    public void depositFunds(Long WalletId , BigDecimal amount) {
        if(amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero.");
        }

        Wallet destinationWallet = walletRepository.findById(WalletId)
                .orElseThrow(()-> new RuntimeException("Source wallet not found"));


        destinationWallet.setBalance(destinationWallet.getBalance().add(amount));

        walletRepository.save(destinationWallet);

        Transaction transaction = new Transaction();
        transaction.setDestinationWallet(destinationWallet);
        transaction.setAmount(amount);
        transaction.setType("DEPOSIT");
        transactionRepository.save(transaction);

    }

    @Transactional
    public void withdrawFunds(Long WalletId, BigDecimal amount) {
        if(amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("withdraw amount must be greater than zero.");
        }

        Wallet Wallet = walletRepository.findById(WalletId)
                .orElseThrow(()-> new ResourceNotFoundException("Source wallet not found"));

        BigDecimal balance = Wallet.getBalance();

        if( amount.compareTo(balance) > 0 ) {
            throw new InsufficientFundsException("You must have enough money");
        }

        Wallet.setBalance(Wallet.getBalance().subtract(amount));

        walletRepository.save(Wallet);

        Transaction transaction = new Transaction();
        transaction.setSourceWallet(Wallet);
        transaction.setAmount(amount);
        transaction.setType("WITHDRAWL");
        transactionRepository.save(transaction);

        System.out.println("The money has been retired succesfully");

    }

}
