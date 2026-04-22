package com.BankingApp.Mapper;

import com.BankingApp.DTO.accountDTO;
import com.BankingApp.model.Account;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter


public class AccountMapper{

    public static Account mapTOAccount(accountDTO accountDTO){
        Account account = new Account(
                accountDTO.getId(),
                accountDTO.getAccountNumber(),
                accountDTO.getCustomerName(),
                accountDTO.getBalance()
        );
        return account;
    }

    public static accountDTO mapTOAccountDTO(Account account){
        accountDTO accountDTO = new accountDTO(
                account.getId(),
                account.getCustomerName(),
                account.getAccountNumber(),
                account.getBalance()
        );
        return accountDTO;
    }
}
