package com.dhammini.digitalwallet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.dhammini.digitalwallet.entity.WalletUser;

public interface WalletUserRepository extends JpaRepository<WalletUser, Long> {

}