package com.dhammini.digitalwallet.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dhammini.digitalwallet.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByFromUserIdOrToUserId(Long fromUserId, Long toUserId);

}
