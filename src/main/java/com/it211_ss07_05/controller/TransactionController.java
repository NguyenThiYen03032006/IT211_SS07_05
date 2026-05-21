package com.it211_ss07_05.controller;

import com.it211_ss07_05.model.TransactionRequest;
import com.it211_ss07_05.service.TransactionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public String transfer(@RequestBody TransactionRequest request) {

        transactionService.performTransaction(request);

        return "Transaction Success";
    }
}