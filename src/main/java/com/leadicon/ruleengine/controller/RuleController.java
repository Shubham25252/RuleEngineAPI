package com.leadicon.ruleengine.controller;

import com.leadicon.ruleengine.model.RuleRequest;
import com.leadicon.ruleengine.model.Transaction;
import com.leadicon.ruleengine.service.RuleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class RuleController {

    private final RuleService ruleService;

    public RuleController(RuleService ruleService) {
        this.ruleService = ruleService;
    }

    @PostMapping("/rules")
    public String addRules(@RequestBody RuleRequest request) {
        ruleService.addRules(request.getRules());
        return "Rules added successfully";
    }

    @GetMapping("/rules")
    public List<String> getRules() {
        return ruleService.getRules();
    }

    @PostMapping("/evaluate")
    public List<Transaction> evaluate(@RequestBody List<Transaction> transactions) {
        return ruleService.evaluate(transactions);
    }
}