package com.expense_tracker.service;

import com.expense_tracker.dto.ExpenseRequest;
import com.expense_tracker.dto.ExpenseResponse;
import com.expense_tracker.entity.ExpenseCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public interface ExpenseService {
    public Page<ExpenseResponse> getAllExpenses(ExpenseCategory expenseCategory, Pageable pageable);

    public ExpenseResponse getExpenseById(Long id);

    public ExpenseResponse createExpense(ExpenseRequest expenseRequest);

    public ExpenseResponse updateExpense(ExpenseRequest expenseRequest, Long id);

    public void deleteExpense(Long id);
}
