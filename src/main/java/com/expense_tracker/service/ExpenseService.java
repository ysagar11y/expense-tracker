package com.expense_tracker.service;

import com.expense_tracker.dto.ExpenseRequest;
import com.expense_tracker.dto.ExpenseResponse;
import com.expense_tracker.entity.ExpenseCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public interface ExpenseService {
     Page<ExpenseResponse> getAllExpenses(ExpenseCategory expenseCategory, Pageable pageable);

     ExpenseResponse getExpenseById(Long id);

     ExpenseResponse createExpense(ExpenseRequest expenseRequest);

     ExpenseResponse updateExpense(ExpenseRequest expenseRequest, Long id);

     void deleteExpense(Long id);
}
