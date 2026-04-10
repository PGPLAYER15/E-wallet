package com.marco.E_wallet.repository;

import com.marco.E_wallet.dto.WalletResponse;
import com.marco.E_wallet.model.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WalletRepository extends JpaRepository<Wallet,Long> {

    @Query("SELECT w FROM Wallet w LEFT JOIN FETCH w.user")
    List<Wallet> findAllWithUser();
}
