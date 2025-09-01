package com.usk.ecommerce.service;

import com.usk.ecommerce.dto.AccountResponse;

public interface BankAccountService {
    AccountResponse debit(String fromaccount, String toAccount, double amount);
}
