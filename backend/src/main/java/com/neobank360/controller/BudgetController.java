package com.neobank360.controller;

import com.neobank360.dto.BudgetSummaryDTO;
import com.neobank360.service.BudgetService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/budgets")
public class BudgetController {

    private final BudgetService budgetService;

    public BudgetController(BudgetService budgetService) {
        this.budgetService = budgetService;
    }

    // ✅ GET SUMMARY
    @GetMapping("/{userId}/{month}")
    public List<BudgetSummaryDTO> getSummary(
            @PathVariable Long userId,
            @PathVariable String month) {

        return budgetService.getBudgetSummary(userId, month);
    }
}