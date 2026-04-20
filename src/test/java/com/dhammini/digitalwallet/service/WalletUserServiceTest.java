package com.dhammini.digitalwallet.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

import java.util.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.dhammini.digitalwallet.entity.WalletUser;
import com.dhammini.digitalwallet.repository.TransactionRepository;
import com.dhammini.digitalwallet.repository.WalletUserRepository;

public class WalletUserServiceTest {

    @Mock
    private WalletUserRepository walletUserRepository;

    @Mock
    private TransactionRepository transactionRepository;

    @InjectMocks
    private WalletUserService walletUserService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // CREATE USER
    @Test
    void testCreateUser() {
        WalletUser user = new WalletUser();

        when(walletUserRepository.save(user)).thenReturn(user);

        WalletUser result = walletUserService.createUser(user);

        assertEquals(0.0, result.getBalance());
        assertTrue(result.isActive());
    }

    // GET ALL USERS
    @Test
    void testGetAllUsers() {
        List<WalletUser> users = new ArrayList<>();
        users.add(new WalletUser());
        users.add(new WalletUser());

        when(walletUserRepository.findAll()).thenReturn(users);

        List<WalletUser> result = walletUserService.getAllUsers();

        assertEquals(2, result.size());
    }

    // ADD MONEY SUCCESS
    @Test
    void testAddMoney_success() {
        WalletUser user = new WalletUser();
        user.setBalance(100);

        when(walletUserRepository.findById(1L)).thenReturn(Optional.of(user));
        when(walletUserRepository.save(user)).thenReturn(user); // ✅ ADD THIS LINE

        WalletUser result = walletUserService.addMoney(1L, 50);

        assertEquals(150, result.getBalance());
    }

    // ADD MONEY USER NOT FOUND
    @Test
    void testAddMoney_userNotFound() {
        when(walletUserRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () -> {
            walletUserService.addMoney(1L, 50);
        });
    }

    // TRANSFER SUCCESS
    @Test
    void testTransferMoney_success() {
        WalletUser fromUser = new WalletUser();
        fromUser.setBalance(500);

        WalletUser toUser = new WalletUser();
        toUser.setBalance(100);

        when(walletUserRepository.findById(1L)).thenReturn(Optional.of(fromUser));
        when(walletUserRepository.findById(2L)).thenReturn(Optional.of(toUser));

        String result = walletUserService.transferMoney(1L, 2L, 100);

        assertEquals("Transfer successful", result);
        assertEquals(400, fromUser.getBalance());
        assertEquals(200, toUser.getBalance());
    }

    // INSUFFICIENT BALANCE
    @Test
    void testTransferMoney_insufficientBalance() {
        WalletUser fromUser = new WalletUser();
        fromUser.setBalance(50);

        WalletUser toUser = new WalletUser();
        toUser.setBalance(100);

        when(walletUserRepository.findById(1L)).thenReturn(Optional.of(fromUser));
        when(walletUserRepository.findById(2L)).thenReturn(Optional.of(toUser));

        String result = walletUserService.transferMoney(1L, 2L, 100);

        assertEquals("Insufficient balance", result);
    }

    // SENDER NOT FOUND
    @Test
    void testTransferMoney_senderNotFound() {
        when(walletUserRepository.findById(1L)).thenReturn(Optional.empty());

        String result = walletUserService.transferMoney(1L, 2L, 100);

        assertEquals("Sender not found", result);
    }

    // RECEIVER NOT FOUND
    @Test
    void testTransferMoney_receiverNotFound() {
        WalletUser fromUser = new WalletUser();
        fromUser.setBalance(500);

        when(walletUserRepository.findById(1L)).thenReturn(Optional.of(fromUser));
        when(walletUserRepository.findById(2L)).thenReturn(Optional.empty());

        String result = walletUserService.transferMoney(1L, 2L, 100);

        assertEquals("Receiver not found", result);
    }

    // INVALID AMOUNT
    @Test
    void testTransferMoney_invalidAmount() {
        String result = walletUserService.transferMoney(1L, 2L, -50);

        assertEquals("Transfer amount must be greater than zero", result);
    }

    // OPTIONAL EDGE CASE
    @Test
    void testTransferMoney_sameUser() {

        String result = walletUserService.transferMoney(1L, 1L, 100);

        assertEquals("Sender and receiver cannot be the same", result);
    }
}