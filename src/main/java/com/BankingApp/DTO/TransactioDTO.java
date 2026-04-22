package com.BankingApp.DTO;

import java.time.LocalDateTime;

public record TransactioDTO(Long id,
                            Long AccountId,
                            String transactionType,
                            double amount,
                            LocalDateTime timestamp){

}
