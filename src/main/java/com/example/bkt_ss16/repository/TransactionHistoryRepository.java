package com.example.bkt_ss16.repository;

import com.example.bkt_ss16.model.entity.TransactionHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface TransactionHistoryRepository extends JpaRepository<TransactionHistory, Long> {
    @Query("SELECT COALESCE(SUM(t.amount), 0) FROM TransactionHistory t WHERE t.wallet.id = :walletId")
    int getTotalAmountByWalletId(Long walletId);


}
