package com.workshop.banking_system.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@Getter
@Setter
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private BigDecimal amount;
    private LocalDateTime transactionDate;
    @ManyToOne
    @JoinColumn(name = "from_account")
    private Account fromAccount;
    @ManyToOne
    @JoinColumn(name = "to_account")
    private Account toAccount;
}
