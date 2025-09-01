package com.usk.ecommerce.feignClinet;

import com.usk.ecommerce.dto.AccountResponse;
import com.usk.ecommerce.dto.FundTransferRequest;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "http://BANK-SERVICE/bank/api/bank")
public interface BankFeignClient {

    @PostMapping("/transfer")
    AccountResponse debitAccount(@RequestBody FundTransferRequest request);
}
