package entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String transactionType; // DEBIT, CREDIT

    private BigDecimal amount;

    private LocalDateTime transactionDate;

    private Long accountId;

    // getters and setters
}
