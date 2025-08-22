package com.finances.walletservice.repository;

import com.finances.walletservice.model.WalletOperationRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WalletOperationRecordRepository extends JpaRepository<WalletOperationRecord, Long> {
}
