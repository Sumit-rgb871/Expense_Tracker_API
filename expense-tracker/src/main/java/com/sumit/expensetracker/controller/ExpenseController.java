package com.sumit.expensetracker.controller;

import com.sumit.expensetracker.dto.ExpenseRequestDTO;
import com.sumit.expensetracker.dto.ExpenseResponseDTO;
import com.sumit.expensetracker.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @PostMapping
    public ExpenseResponseDTO saveExpense(
            @Valid @RequestBody ExpenseRequestDTO expenseRequestDTO) {

        return expenseService.saveExpense(expenseRequestDTO);
    }
    @GetMapping
    public List<ExpenseResponseDTO> getAllExpenses() {
        return expenseService.getAllExpenses();
    }


    @GetMapping("/{id}")
    public ExpenseResponseDTO getExpenseById(@PathVariable Long id) {
        return expenseService.getExpenseById(id);
    }
    @PutMapping("/{id}")
    public ExpenseResponseDTO updateExpense(
            @PathVariable Long id,
            @Valid @RequestBody ExpenseRequestDTO expenseRequestDTO) {

        return expenseService.updateExpense(id, expenseRequestDTO);
    }

    @DeleteMapping("/{id}")
    public String deleteExpense(@PathVariable Long id) {

        return expenseService.deleteExpense(id);
    }
}