package com.expense_tracker.dto;

import com.expense_tracker.entity.Expense;
import com.expense_tracker.entity.ExpenseCategory;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ExpenseResponse(Long id, String title, BigDecimal amount, ExpenseCategory expenseCategory, LocalDate expenseDate) {
    public static ExpenseResponse from(Expense expense){
        return new ExpenseResponse(expense.getId(), expense.getTitle(),expense.getAmount(),expense.getExpenseCategory(),expense.getExpenseDate());
    }
}
