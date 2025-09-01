package com.usk.ecommerce.serviceimpl;

import com.usk.ecommerce.dto.AccountResponse;
import com.usk.ecommerce.dto.FundTransferRequest;
import com.usk.ecommerce.exception.PaymentFailedException;
import com.usk.ecommerce.feignClinet.BankFeignClient;
import com.usk.ecommerce.service.BankAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BankAccountServiceImpl implements BankAccountService {

    @Autowired
    private BankFeignClient bankFeignClient;

    @Override
    @Transactional
    public AccountResponse debit(String fromAccount, String toAccount, double amount ) {
        FundTransferRequest request = new FundTransferRequest(fromAccount,toAccount,amount);
        try{
            return bankFeignClient.debitAccount(request);
        }catch (Exception e){
            e.printStackTrace();
            System.out.println(e);
            String error= "Error while communicating with bank or transaction failed";
//            return new BankDebitCreditResponse(false,error,accountNo,0.0,null);
            throw new PaymentFailedException(error);
        }
    }
}
