package com.BankingApp.Controller;

import com.BankingApp.DTO.TransactioDTO;
import com.BankingApp.DTO.accountDTO;
import com.BankingApp.Service.IMPL.AccountServiceIMPL;
import com.BankingApp.model.Account;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/aconts")
public class AccountController {

    private final AccountServiceIMPL accountServiceIMPL;

    public AccountController(AccountServiceIMPL accountServiceIMPL) {
        this.accountServiceIMPL = accountServiceIMPL;
    }

    @PostMapping
    public ResponseEntity<accountDTO> creatAccount(@RequestBody accountDTO accountDTO){
        accountDTO createdAccount = accountServiceIMPL.createAccount(accountDTO);
        return ResponseEntity.ok(createdAccount);
    }

    @GetMapping("/{id}")
    public ResponseEntity<accountDTO>getaccountById(@PathVariable Long id){
        return new ResponseEntity<>(accountServiceIMPL.getAccountById(id),HttpStatus.OK);
    }

    @PutMapping("/{id}/deposit")
    public ResponseEntity<accountDTO> deposit(@PathVariable Long id, @RequestBody Map<String, Double> request){
        Double amount = request.get("amount");
        if (amount == null) {
            throw new IllegalArgumentException("Amount is required");
        }
        return new ResponseEntity<>(accountServiceIMPL.deposit(id, amount), HttpStatus.OK);
    }

    @PutMapping("/{id}/withdraw")
    public ResponseEntity<Void> withdraw(@PathVariable Long id, @RequestBody Map<String, Double> request){
        Double amount = request.get("amount");
        if (amount == null) {
            throw new IllegalArgumentException("Amount is required");}
        accountServiceIMPL.withdraw(id, amount);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PostMapping("/transfer")
    public ResponseEntity<Account> transfer(@PathVariable Long fromAccountId, Long toAccountId, Double Amount){
        accountServiceIMPL.transfer(fromAccountId, toAccountId, Amount);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<accountDTO>> getAllAccounts(){
        return new ResponseEntity<>(accountServiceIMPL.getAllAccounts(), HttpStatus.OK);
    }

    @PutMapping
    public ResponseEntity<accountDTO> updateAccount(Long id , accountDTO accountDTO){
        return new ResponseEntity<>(accountServiceIMPL.updateAccount(id, accountDTO), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public void deleteAccount(Long id){
        accountServiceIMPL.deleteAccount(id);
    }


    //build transaction restapi

    @GetMapping("/{accountId}/transactions")
    public ResponseEntity<List<TransactioDTO>> getAccountTransactions(@PathVariable Long accountId){
        List <TransactioDTO> transactions = accountServiceIMPL.getAccountTransactions(accountId);

        return ResponseEntity.ok(transactions);
    }



}
