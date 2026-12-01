package com.expense_tracker.dto;

import com.expense_tracker.entity.ExpenseCategory;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ExpenseRequest(
        @NotBlank(message = "title cannot be empty")
        @Size(max = 200, message = "title must be at most 200 characters")
        String title,

        @NotNull(message = "amount cannot be empty")
        @Positive(message = "amount must be positive")
        @Digits(integer = 10, fraction = 2, message = "amount must have at most 10 integer digits and 2 decimal places")
        BigDecimal amount,

        @NotNull(message = "category is required")
        ExpenseCategory expenseCategory,

        @NotNull(message = "expense date is required")
        @PastOrPresent(message = "expense date cannot be in the future")
        LocalDate expenseDate
) {
}

