package org.example.bai3.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class WithdrawDto {

    @NotNull(message = "Không được để trống")
    @Positive(message = "Số tiền phải > 0")
    private Long withdrawAmount;

    public Long getWithdrawAmount() {
        return withdrawAmount;
    }
    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}
