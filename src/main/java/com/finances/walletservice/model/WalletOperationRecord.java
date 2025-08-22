package com.finances.walletservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class WalletOperationRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "wallet_id", nullable = false,  updatable = false)
    private Long walletId;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false, updatable = false)
    private WalletOperationType type;

    @Column(name = "datetime", nullable = false, updatable = false)
    private LocalDateTime datetime;

    @Column(name = "amount", nullable = false, updatable = false)
    private float amount;

    public WalletOperationRecord(Long walletId, WalletOperationType type, LocalDateTime timestamp, float amount) {
        this.walletId = walletId;
        this.type = type;
        this.datetime = timestamp;
        this.amount = amount;
    }

    public WalletOperationRecord(Long walletId, WalletOperationType type, float amount) {
        this.walletId = walletId;
        this.type = type;
        this.datetime = LocalDateTime.now();
        this.amount = amount;
    }
}
