package com.expense_tracker.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "expense")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @Column(name = "title", length = 200, nullable = false)
    private String title;

    @Setter
    @NotNull
    @Positive
    @Column(name = "amount", precision = 12, scale = 2, nullable = false)
    private BigDecimal amount;

    @Setter
    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "category", length = 50, nullable = false)
    private ExpenseCategory expenseCategory;

    @Setter
    @NotNull
    @Column(name = "expense_date", nullable = false)
    private LocalDate expenseDate;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Builder
    public Expense(
            String title,
            BigDecimal amount,
            ExpenseCategory expenseCategory,
            LocalDate expenseDate
    ) {
        this.title = title;
        this.amount = amount;
        this.expenseCategory = expenseCategory;
        this.expenseDate = expenseDate;
    }
}
