package com.dhammini.digitalwallet.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dhammini.digitalwallet.entity.Transaction;
import com.dhammini.digitalwallet.entity.WalletUser;
import com.dhammini.digitalwallet.repository.TransactionRepository;
import com.dhammini.digitalwallet.repository.WalletUserRepository;
import java.time.LocalDateTime;
@Service
public class WalletUserService {

    @Autowired
    private WalletUserRepository walletUserRepository;
    
    @Autowired
    private TransactionRepository transactionRepository;
    
    public WalletUser createUser(WalletUser user) {
        user.setBalance(0.0);
        user.setActive(true);
        return walletUserRepository.save(user);
    }

    public List<WalletUser> getAllUsers() {
        return walletUserRepository.findAll();
    }
    public WalletUser addMoney(Long userId, double amount) {
        WalletUser user = walletUserRepository.findById(userId).orElseThrow();
        user.setBalance(user.getBalance() + amount);
        return walletUserRepository.save(user);
    }
    public String transferMoney(Long fromUserId, Long toUserId, double amount) {

        if (fromUserId.equals(toUserId)) {
            return "Sender and receiver cannot be the same";
        }

        if (amount <= 0) {
            return "Transfer amount must be greater than zero";
        }

        WalletUser fromUser = walletUserRepository.findById(fromUserId).orElse(null);
        WalletUser toUser = walletUserRepository.findById(toUserId).orElse(null);

        if (fromUser == null) {
            return "Sender not found";
        }

        if (toUser == null) {
            return "Receiver not found";
        }

        if (fromUser.getBalance() < amount) {
            return "Insufficient balance";
        }

        fromUser.setBalance(fromUser.getBalance() - amount);
        toUser.setBalance(toUser.getBalance() + amount);

        walletUserRepository.save(fromUser);
        walletUserRepository.save(toUser);

        Transaction transaction = new Transaction(
                fromUserId,
                toUserId,
                amount,
                LocalDateTime.now()
        );

        transactionRepository.save(transaction);

        return "Transfer successful";
    }

}