package com.BankingApp.Service;

import com.BankingApp.DTO.TransactioDTO;
import com.BankingApp.DTO.accountDTO;

import java.util.List;


public interface AccountService {

  accountDTO createAccount(accountDTO account);

  accountDTO getAccountById(Long id);

  accountDTO updateAccount(Long id, accountDTO account);

  void deleteAccount(Long id);

  accountDTO deposit(Long id, Double amount);

  void withdraw(Long id, Double amount);

  accountDTO transfer(Long fromAccountId, Long toAccountId, Double amount);

  List<accountDTO> getAllAccounts();

  List<TransactioDTO> getAccountTransactions(Long accountId);


}
