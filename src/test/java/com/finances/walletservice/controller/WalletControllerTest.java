package com.finances.walletservice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.finances.walletservice.dto.WalletOperationDto;
import com.finances.walletservice.exception.NotEnoughBalanceException;
import com.finances.walletservice.model.Wallet;
import com.finances.walletservice.model.WalletOperationType;
import com.finances.walletservice.service.WalletService;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(WalletController.class)
class WalletControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private WalletService walletService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testPerformWalletBalanceValidRequestReturnsWallet() throws Exception {
        WalletOperationDto dto = new WalletOperationDto(1L, WalletOperationType.DEPOSIT, 1000F);
        Wallet wallet = new Wallet(dto.walletId(), dto.amount() + 2000F, LocalDateTime.now(), null);

        when(walletService.performWalletOperation(any(WalletOperationDto.class))).thenReturn(wallet);

        mockMvc.perform(post("/api/v1/wallet")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(wallet.getId().toString()))
                .andExpect(jsonPath("$.balance").value(wallet.getBalance()));
    }

    @Test
    void testPerformWalletOperationInvalidJsonBadRequest() throws Exception {
        mockMvc.perform(post("/api/v1/wallet")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{ invalid json }"))
                .andExpect(status().isBadRequest())
                .andDo(result -> System.out.println(result.getResponse().getContentAsString()));
    }

    @Test
    void testPerformWalletOperationNotEnoughOperationReturnsBadRequest() throws Exception {
        WalletOperationDto dto = new WalletOperationDto(1L, WalletOperationType.DEPOSIT, 1000F);

        when(walletService.performWalletOperation(any(WalletOperationDto.class)))
                .thenThrow(NotEnoughBalanceException.class);

        mockMvc.perform(post("/api/v1/wallet")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testGetWallet() throws Exception {
        Wallet wallet = new Wallet(1L, 1000F, LocalDateTime.now(), null);
        when(walletService.findWalletById(wallet.getId())).thenReturn(wallet);

        mockMvc.perform(get("/api/v1/wallets/{id}", wallet.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(wallet.getId().toString()))
                .andExpect(jsonPath("$.balance").value(wallet.getBalance()));
    }

    @Test
    void testGetWalletNonExistingWalletReturnsNotFound() throws Exception {
        Long walletId = 1L;
        when(walletService.findWalletById(walletId))
                .thenThrow(EntityNotFoundException.class);

        mockMvc.perform(get("/api/v1/wallets/{id}", walletId)).andExpect(status().isNotFound());
    }
}
