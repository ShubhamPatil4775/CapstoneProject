package com.usk.bank.repository;

import com.usk.bank.entity.BankTransaction;
import com.usk.bank.entity.TransactionType;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Date;
import java.util.List;

public interface BankTransactionRepository extends MongoRepository<BankTransaction,String> {
    List<BankTransaction> findByAccountNumberOrderByTransactionDateDesc(String accountNumber);
    List<BankTransaction> findByAccountNumberAndTransactionDateBetweenOrderByTransactionDateDesc(String accountNumber, Date startDate, Date endDate);
    List<BankTransaction> findByAccountNumberAndTypeOrderByTransactionDateDesc(String accountNumber, TransactionType type);
    boolean existsByTransactionId(String Transaction);
}
