package com.BankingApp.DTO;

import lombok.*;

@Data
@AllArgsConstructor
public class accountDTO {

    private Long id;
    private String customerName;
    private String accountNumber;
    private double balance;

}
