package com.finances.walletservice.model;

import com.finances.walletservice.exception.NotEnoughBalanceException;

import java.util.function.BiFunction;

public enum WalletOperationType {
    DEPOSIT((wallet, amount) -> { wallet.setBalance(wallet.getBalance() + amount); return wallet; }),
    WITHDRAW((wallet, amount) -> {
        synchronized (wallet){
            if (wallet.getBalance() < amount) {
                throw new NotEnoughBalanceException("Wallet " + wallet.getId() + " has not enough balance to withdraw "
                        + amount + ". Current balance: " + wallet.getBalance());
            }
            wallet.setBalance(wallet.getBalance() - amount);
            return wallet;
        }
    });

    private final BiFunction<Wallet, Float, Wallet> operation;

    WalletOperationType(BiFunction<Wallet, Float, Wallet> operation) {
        this.operation = operation;
    }

    public Wallet applyOperation(Wallet wallet, Float amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        return operation.apply(wallet, amount);
    }
}
