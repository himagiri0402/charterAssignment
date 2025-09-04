package com.retailer.demoProject.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class CustomerDTO {
    private String customerId;
   private LocalDate transactionDate;
   private double amount;
}
 