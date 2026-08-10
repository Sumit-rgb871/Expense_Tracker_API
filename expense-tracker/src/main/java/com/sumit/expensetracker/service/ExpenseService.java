package com.sumit.expensetracker.service;

import com.sumit.expensetracker.dto.ExpenseRequestDTO;
import com.sumit.expensetracker.dto.ExpenseResponseDTO;
import com.sumit.expensetracker.entity.Category;
import com.sumit.expensetracker.entity.Expense;
import com.sumit.expensetracker.entity.User;
import com.sumit.expensetracker.exception.ResourceNotFoundException;
import com.sumit.expensetracker.reposiratory.CategoryRepository;
import com.sumit.expensetracker.reposiratory.ExpenseRepository;
import com.sumit.expensetracker.reposiratory.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public ExpenseService(ExpenseRepository expenseRepository,
                          UserRepository userRepository,
                          CategoryRepository categoryRepository) {

        this.expenseRepository = expenseRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
    }

    // CREATE EXPENSE
    public ExpenseResponseDTO saveExpense(ExpenseRequestDTO expenseRequestDTO) {

        Optional<User> optionalUser =
                userRepository.findById(expenseRequestDTO.getUserId());

        if (optionalUser.isEmpty()) {
            throw new ResourceNotFoundException(
                    "User not found with ID: " + expenseRequestDTO.getUserId());
        }

        Optional<Category> optionalCategory =
                categoryRepository.findById(expenseRequestDTO.getCategoryId());

        if (optionalCategory.isEmpty()) {
            throw new ResourceNotFoundException(
                    "Category not found with ID: " + expenseRequestDTO.getCategoryId());
        }

        User user = optionalUser.get();
        Category category = optionalCategory.get();

        Expense expense = new Expense();

        expense.setTitle(expenseRequestDTO.getTitle());
        expense.setAmount(expenseRequestDTO.getAmount());
        expense.setDescription(expenseRequestDTO.getDescription());
        expense.setDate(expenseRequestDTO.getDate());

        expense.setUser(user);
        expense.setCategory(category);

        Expense savedExpense = expenseRepository.save(expense);

        ExpenseResponseDTO responseDTO = new ExpenseResponseDTO();

        responseDTO.setId(savedExpense.getId());
        responseDTO.setTitle(savedExpense.getTitle());
        responseDTO.setAmount(savedExpense.getAmount());
        responseDTO.setDescription(savedExpense.getDescription());
        responseDTO.setDate(savedExpense.getDate());

        responseDTO.setUserName(savedExpense.getUser().getName());
        responseDTO.setCategoryName(savedExpense.getCategory().getName());

        return responseDTO;
    }

    // GET ALL EXPENSES
    public List<ExpenseResponseDTO> getAllExpenses() {

        List<Expense> expenses = expenseRepository.findAll();

        List<ExpenseResponseDTO> responseList = new ArrayList<>();

        for (Expense expense : expenses) {

            ExpenseResponseDTO responseDTO = new ExpenseResponseDTO();

            responseDTO.setId(expense.getId());
            responseDTO.setTitle(expense.getTitle());
            responseDTO.setAmount(expense.getAmount());
            responseDTO.setDescription(expense.getDescription());
            responseDTO.setDate(expense.getDate());

            responseDTO.setUserName(expense.getUser().getName());
            responseDTO.setCategoryName(expense.getCategory().getName());

            responseList.add(responseDTO);
        }

        return responseList;
    }

    // GET EXPENSE BY ID
    public ExpenseResponseDTO getExpenseById(Long id) {

        Optional<Expense> optionalExpense = expenseRepository.findById(id);

        if (optionalExpense.isPresent()) {

            Expense expense = optionalExpense.get();

            ExpenseResponseDTO responseDTO = new ExpenseResponseDTO();

            responseDTO.setId(expense.getId());
            responseDTO.setTitle(expense.getTitle());
            responseDTO.setAmount(expense.getAmount());
            responseDTO.setDescription(expense.getDescription());
            responseDTO.setDate(expense.getDate());

            responseDTO.setUserName(expense.getUser().getName());
            responseDTO.setCategoryName(expense.getCategory().getName());

            return responseDTO;
        }

        throw new ResourceNotFoundException("Expense not found with ID: " + id);
    }

    // UPDATE EXPENSE
    public ExpenseResponseDTO updateExpense(Long id, ExpenseRequestDTO expenseRequestDTO) {

        Optional<Expense> optionalExpense = expenseRepository.findById(id);

        if (optionalExpense.isEmpty()) {
            throw new ResourceNotFoundException("Expense not found with ID: " + id);
        }

        Optional<User> optionalUser =
                userRepository.findById(expenseRequestDTO.getUserId());

        if (optionalUser.isEmpty()) {
            throw new ResourceNotFoundException(
                    "User not found with ID: " + expenseRequestDTO.getUserId());
        }

        Optional<Category> optionalCategory =
                categoryRepository.findById(expenseRequestDTO.getCategoryId());

        if (optionalCategory.isEmpty()) {
            throw new ResourceNotFoundException(
                    "Category not found with ID: " + expenseRequestDTO.getCategoryId());
        }

        Expense expense = optionalExpense.get();

        expense.setTitle(expenseRequestDTO.getTitle());
        expense.setAmount(expenseRequestDTO.getAmount());
        expense.setDescription(expenseRequestDTO.getDescription());
        expense.setDate(expenseRequestDTO.getDate());

        expense.setUser(optionalUser.get());
        expense.setCategory(optionalCategory.get());

        Expense updatedExpense = expenseRepository.save(expense);

        ExpenseResponseDTO responseDTO = new ExpenseResponseDTO();

        responseDTO.setId(updatedExpense.getId());
        responseDTO.setTitle(updatedExpense.getTitle());
        responseDTO.setAmount(updatedExpense.getAmount());
        responseDTO.setDescription(updatedExpense.getDescription());
        responseDTO.setDate(updatedExpense.getDate());

        responseDTO.setUserName(updatedExpense.getUser().getName());
        responseDTO.setCategoryName(updatedExpense.getCategory().getName());

        return responseDTO;
    }

    // DELETE EXPENSE
    public String deleteExpense(Long id) {

        if (!expenseRepository.existsById(id)) {
            throw new ResourceNotFoundException("Expense not found with ID: " + id);
        }

        expenseRepository.deleteById(id);

        return "Expense deleted successfully";
    }
}