package com.finances.walletservice.service;

import com.finances.walletservice.dto.WalletOperationDto;
import com.finances.walletservice.model.Wallet;
import com.finances.walletservice.model.WalletOperationType;
import com.finances.walletservice.repository.WalletRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class WalletService {

    @Autowired
    private WalletRepository walletRepository;

    @Autowired
    private WalletOperationRecordService operationRecordService;

    @Transactional
    public Wallet createWallet() {
        Wallet wallet = new Wallet(0.0f, LocalDateTime.now(), null);
        return walletRepository.save(wallet);
    }

//    @Transactional
//    public void performWalletOperation(WalletOperationDto dto) {
//        if (dto.operationType() == WalletOperationType.DEPOSIT)
//            walletRepository.updateBalance(dto.walletId(), dto.amount());
//        else if (dto.operationType() == WalletOperationType.WITHDRAW)
//            walletRepository.updateBalance(dto.walletId(), -dto.amount());
//        operationRecordService.create(dto.walletId(), dto.operationType(), dto.amount());
//    }

    //    public Wallet performOperationAndGetWallet(WalletOperationDto dto) {
//        performWalletOperation(dto);
//        return findWalletById(dto.walletId());
//    }

    @Transactional(readOnly = true)
    public Wallet findWalletById(Long id) {
        return walletRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Wallet with id = " + id + " not found"));
    }

    @Transactional
    public Wallet performWalletOperation(WalletOperationDto dto) {
        Wallet wallet = findWalletById(dto.walletId());

        wallet = walletRepository.save(dto.operationType().applyOperation(wallet, dto.amount()));
        operationRecordService.create(wallet.getId(), dto.operationType(), dto.amount());
        return wallet;
    }
}
