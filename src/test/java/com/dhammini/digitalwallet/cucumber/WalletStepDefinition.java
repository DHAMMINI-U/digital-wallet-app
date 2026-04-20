package com.dhammini.digitalwallet.cucumber;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.any;

import java.util.Optional;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.dhammini.digitalwallet.entity.WalletUser;
import com.dhammini.digitalwallet.repository.TransactionRepository;
import com.dhammini.digitalwallet.repository.WalletUserRepository;
import com.dhammini.digitalwallet.service.WalletUserService;

import io.cucumber.java.en.*;

public class WalletStepDefinition {

    @Mock
    private WalletUserRepository walletUserRepository;

    @Mock
    private TransactionRepository transactionRepository;

    @InjectMocks
    private WalletUserService walletUserService;

    private WalletUser sender;
    private WalletUser receiver;
    private String result;

    public WalletStepDefinition() {
        MockitoAnnotations.openMocks(this);
    }

    // SUCCESS SCENARIO
    @Given("sender has sufficient balance")
    public void sender_has_balance() {
        sender = new WalletUser();
        sender.setBalance(500);

        when(walletUserRepository.findById(1L)).thenReturn(Optional.of(sender));
    }

    @And("receiver exists")
    public void receiver_exists() {
        receiver = new WalletUser();
        receiver.setBalance(100);

        when(walletUserRepository.findById(2L)).thenReturn(Optional.of(receiver));
    }

    @When("sender transfers 100 to receiver")
    public void transfer_money() {
        when(transactionRepository.save(any())).thenReturn(null); // important
        result = walletUserService.transferMoney(1L, 2L, 100);
    }

    @Then("transfer should be successful")
    public void verify_transfer() {
        assertEquals("Transfer successful", result);
    }

    // INSUFFICIENT BALANCE
    @Given("sender has low balance")
    public void sender_has_low_balance() {
        sender = new WalletUser();
        sender.setBalance(50);

        when(walletUserRepository.findById(1L)).thenReturn(Optional.of(sender));
    }

    @Then("transfer should fail with insufficient balance")
    public void insufficient_balance() {
        assertEquals("Insufficient balance", result);
    }

    // SENDER NOT FOUND
    @Given("sender does not exist")
    public void sender_not_found() {
        when(walletUserRepository.findById(1L)).thenReturn(Optional.empty());
    }

    @Then("transfer should fail with sender not found")
    public void sender_not_found_result() {
        assertEquals("Sender not found", result);
    }

    // RECEIVER NOT FOUND
    @And("receiver does not exist")
    public void receiver_not_found() {
        when(walletUserRepository.findById(2L)).thenReturn(Optional.empty());
    }

    @Then("transfer should fail with receiver not found")
    public void receiver_not_found_result() {
        assertEquals("Receiver not found", result);
    }

    // INVALID AMOUNT
    @When("sender transfers negative amount")
    public void transfer_negative_amount() {
        result = walletUserService.transferMoney(1L, 2L, -50);
    }

    @Then("transfer should fail with invalid amount")
    public void invalid_amount() {
        assertEquals("Transfer amount must be greater than zero", result);
    }

    // SAME USER
    @Given("sender and receiver are same")
    public void sender_and_receiver_are_same() {

        sender = new WalletUser();
        sender.setBalance(500);

        when(walletUserRepository.findById(1L)).thenReturn(Optional.of(sender));
    }

    @When("sender transfers to same user")
    public void sender_transfers_to_same_user() {

        result = walletUserService.transferMoney(1L, 1L, 100);
    }

    @Then("transfer should fail for same user")
    public void transfer_should_fail_for_same_user() {

        assertEquals("Sender and receiver cannot be the same", result);
    }
}