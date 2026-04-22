package com.BankingApp.Repository;

import com.BankingApp.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface acountRepository extends JpaRepository<Account, Long> {
}
