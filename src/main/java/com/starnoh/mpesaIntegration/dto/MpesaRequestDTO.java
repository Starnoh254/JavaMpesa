package com.starnoh.mpesaIntegration.dto;


import java.math.BigDecimal;

public class MpesaRequestDTO {

    private String phoneNumber;
    private BigDecimal amount;

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

}
