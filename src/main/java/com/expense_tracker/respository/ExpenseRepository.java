package com.expense_tracker.respository;

import com.expense_tracker.entity.Expense;
import com.expense_tracker.entity.ExpenseCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    Page<Expense> findByExpenseCategory(ExpenseCategory expenseCategory, Pageable pageable);

}
