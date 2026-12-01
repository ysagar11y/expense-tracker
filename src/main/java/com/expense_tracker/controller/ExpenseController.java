package com.expense_tracker.controller;

import com.expense_tracker.dto.ExpenseRequest;
import com.expense_tracker.dto.ExpenseResponse;

import com.expense_tracker.entity.ExpenseCategory;
import com.expense_tracker.service.ExpenseService;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;


@RestController
@RequestMapping("/v1/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @PostMapping
    public ResponseEntity<ExpenseResponse> create(@Valid @RequestBody ExpenseRequest expenseRequest){
         ExpenseResponse expenseResponse = expenseService.createExpense(expenseRequest);
         URI location= ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(expenseResponse.id()).toUri();
         return ResponseEntity.created(location).body(expenseResponse);
    }

    @GetMapping
    public ResponseEntity<Page<ExpenseResponse>> getAllExpense(@RequestParam(required = false) ExpenseCategory expenseCategory, @PageableDefault(sort = "id") Pageable pageable){
        Page<ExpenseResponse> expenseResponses = expenseService.getAllExpenses(expenseCategory,pageable);
        return ResponseEntity.ok(expenseResponses);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<ExpenseResponse> getExpenseById(@PathVariable Long id){
        ExpenseResponse expenseResponse = expenseService.getExpenseById(id);
        return ResponseEntity.ok(expenseResponse);
    }

    @PutMapping(value= "/{id}")
    public ResponseEntity<ExpenseResponse> updateExpense(@Valid @RequestBody ExpenseRequest expenseRequest, @PathVariable Long id){
        ExpenseResponse expenseResponse = expenseService.updateExpense(expenseRequest,id);
        return ResponseEntity.ok(expenseResponse);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        expenseService.deleteExpense(id);
        return ResponseEntity.noContent().build();
    }
}
