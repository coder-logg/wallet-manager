package com.finances.walletservice.dto;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.finances.walletservice.model.WalletOperationType;
import jakarta.validation.constraints.Min;

@JsonSerialize
public record WalletOperationDto(
        Long walletId,
        WalletOperationType operationType,
        @Min(0)
        Float amount
) {

}
