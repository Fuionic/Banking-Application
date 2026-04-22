package com.BankingApp.Service.IMPL;

import com.BankingApp.DTO.TransactioDTO;
import com.BankingApp.DTO.accountDTO;
import com.BankingApp.ExceptionHandling.AccountException;
import com.BankingApp.Mapper.AccountMapper;
import com.BankingApp.Repository.TransactionRepository;
import com.BankingApp.Repository.acountRepository;
import com.BankingApp.Service.AccountService;
import com.BankingApp.model.Account;
import com.BankingApp.model.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountServiceIMPL implements AccountService {

    private acountRepository accountRepository;
    private TransactionRepository transactionRepository;
    private static final String TransactionType_Deposit = "Deposit";
    private static final String TransactionType_withdraw = "WithDraw";
    private static final String TransactionType_transfer = "Transfer";

    @Autowired
    public AccountServiceIMPL(acountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    @Override
    public accountDTO createAccount(accountDTO account) {
        Account accountEntity = AccountMapper.mapTOAccount(account);
        Account savedAccount = accountRepository.save(accountEntity);
        return AccountMapper.mapTOAccountDTO(savedAccount);
    }

    @Override
    public accountDTO getAccountById(Long id) {
        Account account = accountRepository.findById(id).orElseThrow(() -> new AccountException("Account not found with id: " + id));
        return AccountMapper.mapTOAccountDTO(account);
    }

    @Override
    public accountDTO deposit(Long id, Double amount) {
        Account account = accountRepository.findById(id).orElseThrow(() -> new AccountException("Account not found with id: " + id));
        account.setBalance(account.getBalance() + amount);
        Account savedAccount = accountRepository.save(account);

        Transaction transaction = new Transaction();
        transaction.setAccountId(id);
        transaction.setAccount(account);
        transaction.setAmount(amount);
        transaction.setTransactionType(TransactionType_Deposit);
        transaction.setTimestamp(LocalDateTime.now());
        transactionRepository.save(transaction);

        return AccountMapper.mapTOAccountDTO(savedAccount);
    }

    @Override
    public void withdraw(Long id, Double amount) {
        Account account = accountRepository.findById(id).orElseThrow(() -> new AccountException("Account not found with id: " + id));
        if (account.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        account.setBalance(account.getBalance() - amount);
        Transaction transaction = new Transaction();
        transaction.setAccountId(id);
        transaction.setTransactionType(TransactionType_withdraw);
        transaction.setAmount(amount);
        transaction.setTimestamp(LocalDateTime.now());
        transactionRepository.save(transaction);
        accountRepository.save(account);

    }

    @Override
    public accountDTO transfer(Long fromAccountId, Long toAccountId, Double amount){
        Account fromAccount = accountRepository.findById(fromAccountId).orElseThrow(() -> new AccountException("Source account not found with id: " + fromAccountId));
        Account toAccount = accountRepository.findById(toAccountId).orElseThrow(() -> new AccountException("Destination account not found with id: " + toAccountId));

        if (fromAccount.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance in source account");
        }

        fromAccount.setBalance(fromAccount.getBalance() - amount);
        toAccount.setBalance(toAccount.getBalance() + amount);

        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);

        Transaction transaction = new Transaction();
        transaction.setAccountId(fromAccountId);
        transaction.setTransactionType(TransactionType_transfer);
        transaction.setAmount(amount);
        transaction.setTimestamp(LocalDateTime.now());
        transactionRepository.save(transaction);

        return AccountMapper.mapTOAccountDTO(fromAccount);
    }

    @Override
    public List<accountDTO> getAllAccounts(){
        List<Account> accounts = accountRepository.findAll();
        accounts.stream().map((account) -> AccountMapper.mapTOAccountDTO(account)).collect(Collectors.toList());
        return null;
    }

    @Override
    public List<TransactioDTO> getAccountTransactions(Long accountId) {
        List<Transaction> transactions = transactionRepository.findByAccountIdOrderByTimestampDesc(accountId);
        List<TransactioDTO> transactionDTOs = transactions.stream().map((transaction) -> mapToTransactionDto(transaction))
                .collect(Collectors.toList());
        return transactionDTOs;
    }

    private TransactioDTO mapToTransactionDto(Transaction transaction){
        return  new TransactioDTO(
                transaction.getId(),
                transaction.getAccountId(),
                transaction.getTransactionType(),
                transaction.getAmount(),
                transaction.getTimestamp()
        );
    }

    @Override
    public accountDTO updateAccount(Long id , accountDTO accountDTO){
        Account account = accountRepository.findById(accountDTO.getId()).orElseThrow(() -> new AccountException("Account not found with id: " + accountDTO.getId()));
        account.setAccountNumber(accountDTO.getAccountNumber());
        account.setCustomerName(accountDTO.getCustomerName());
        account.setBalance(accountDTO.getBalance());
        Account updatedAccount = accountRepository.save(account);
        return AccountMapper.mapTOAccountDTO(updatedAccount);
    }

    @Override
    public void deleteAccount(Long id){
        Account account = accountRepository.findById(id).orElseThrow(() -> new AccountException("Account not found with id: " + id));
        accountRepository.deleteById(id);
    }








}
