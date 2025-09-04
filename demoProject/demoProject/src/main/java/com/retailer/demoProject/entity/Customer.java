package com.retailer.demoProject.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name = "customer")
public class Customer {
    @Id
    @Column(name = "customer_id")
    private Integer customerId;
    @Column(name = "transaction_date")
    private LocalDate transactionDate;
    @Column(name = "amount")
    private Integer amount;

}
 