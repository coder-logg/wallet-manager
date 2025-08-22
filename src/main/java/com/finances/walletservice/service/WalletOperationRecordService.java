package com.finances.walletservice.service;

import com.finances.walletservice.model.Wallet;
import com.finances.walletservice.model.WalletOperationRecord;
import com.finances.walletservice.model.WalletOperationType;
import com.finances.walletservice.repository.WalletOperationRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class WalletOperationRecordService {
    @Autowired
    private WalletOperationRecordRepository walletOperationRecordRepository;

    @Transactional
    public WalletOperationRecord create(WalletOperationRecord walletOperationRecord) {
        return walletOperationRecordRepository.save(walletOperationRecord);
    }

    @Transactional
    public WalletOperationRecord create(Long walletId, WalletOperationType type, float amount){
        return walletOperationRecordRepository.save(new WalletOperationRecord(walletId, type, amount));
    }
}
