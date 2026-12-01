package com.expense_tracker.service;

import com.expense_tracker.dto.ExpenseRequest;
import com.expense_tracker.dto.ExpenseResponse;
import com.expense_tracker.entity.Expense;
import com.expense_tracker.entity.ExpenseCategory;
import com.expense_tracker.exception.ExpenseNotFoundException;
import com.expense_tracker.respository.ExpenseRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.awt.*;

@Service
@Transactional()
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepository;

    public ExpenseServiceImpl(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    @Transactional(readOnly = true)
    @Override
    public Page<ExpenseResponse> getAllExpenses(ExpenseCategory expenseCategory, Pageable pageable) {
        Page<Expense> safePage = expenseCategory != null
                ? expenseRepository.findByExpenseCategory(expenseCategory, pageable)
                : expenseRepository.findAll(pageable);
        return safePage.map(ExpenseResponse::form);
    }

    @Transactional(readOnly = true)
    @Override
    public ExpenseResponse getExpenseById(Long id) {
        Expense expense = findOrThrow(id);
        return ExpenseResponse.form(expense);
    }

    @Override
    public ExpenseResponse createExpense(ExpenseRequest expenseRequest) {
        ExpenseCategory status = expenseRequest.expenseCategory() != null
                ? expenseRequest.expenseCategory()
                : ExpenseCategory.HOUSE;
        Expense expense = Expense.builder()
                .title(expenseRequest.title())
                .amount(expenseRequest.amount())
                .expenseCategory(status)
                .expenseDate(expenseRequest.expenseDate())
                .build();
        expenseRepository.save(expense);
        return ExpenseResponse.form(expense);
    }

    @Override
    public ExpenseResponse updateExpense(ExpenseRequest expenseRequest, Long id) {
        Expense expense = findOrThrow(id);
        expense.setTitle(expenseRequest.title());
        expense.setAmount(expenseRequest.amount());
        expense.setExpenseCategory(expenseRequest.expenseCategory());
        expense.setExpenseDate(expenseRequest.expenseDate());
        expenseRepository.save(expense);
        return ExpenseResponse.form(expense);
    }

    @Override
    public void deleteExpense(Long id) {
        Expense expense = findOrThrow(id);
        expenseRepository.delete(expense);
    }

    public Expense findOrThrow(Long id){
        return expenseRepository.findById(id).orElseThrow(()-> new ExpenseNotFoundException("Expense not found with id: " + id));
    }
}
