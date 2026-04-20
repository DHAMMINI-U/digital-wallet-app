package com.dhammini.digitalwallet.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.dhammini.digitalwallet.entity.WalletUser;
import com.dhammini.digitalwallet.service.WalletUserService;

@RestController
@RequestMapping("/users")
public class WalletUserController {

    @Autowired
    private WalletUserService walletUserService;

    @PostMapping
    public WalletUser createUser(@RequestBody WalletUser user) {
        return walletUserService.createUser(user);
    }

    @GetMapping
    public List<WalletUser> getAllUsers() {
        return walletUserService.getAllUsers();
    }
    @PostMapping("/{id}/add-money")
    public WalletUser addMoney(@PathVariable Long id, @RequestParam double amount) {
        return walletUserService.addMoney(id, amount);
    }
    @PostMapping("/transfer")
    public String transferMoney(@RequestParam Long fromUserId,
                                @RequestParam Long toUserId,
                                @RequestParam double amount) {

        return walletUserService.transferMoney(fromUserId, toUserId, amount);
    }
}