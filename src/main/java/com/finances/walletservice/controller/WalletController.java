package com.finances.walletservice.controller;

import com.finances.walletservice.dto.WalletOperationDto;
import com.finances.walletservice.model.Wallet;
import com.finances.walletservice.service.WalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/")
public class WalletController {
    @Autowired
    private WalletService walletService;

    @PostMapping("/wallets")
    public ResponseEntity<Wallet> createWallet(){
        return ResponseEntity.ok(walletService.createWallet());
    }

    @PostMapping("/wallet")
    public ResponseEntity<Wallet> performWalletOperation(@RequestBody WalletOperationDto dto){
        return ResponseEntity.ok(walletService.performWalletOperation(dto));
    }

    @GetMapping("/wallets/{id}")
    public ResponseEntity<Wallet> getWallet(@PathVariable Long id){
        return ResponseEntity.ok(walletService.findWalletById(id));
    }
}
