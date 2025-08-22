package com.finances.walletservice.repository;

import com.finances.walletservice.model.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface WalletRepository extends JpaRepository<Wallet, Long> {

    @Transactional
    @Modifying
    @Query(value = """
        UPDATE wallet
        SET balance = balance + ?2
        WHERE id = ?1 AND (?2 >= 0 OR balance >= ABS(?2));
     """, nativeQuery = true)
    void updateBalance(Long walletId, Float amount);
}
