package com.usk.bank.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

public class AccountRegistrationRequest {
    private String accountHolderName;
    @NotBlank
    @Email
    private String email;
    private Long mobileNo;

    public AccountRegistrationRequest() {
    }

    public AccountRegistrationRequest(String accountHolderName, String email, Long mobileNo) {
        this.accountHolderName = accountHolderName;
        this.email = email;
        this.mobileNo = mobileNo;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(Long mobileNo) {
        this.mobileNo = mobileNo;
    }
}
