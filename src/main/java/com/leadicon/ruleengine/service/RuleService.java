package com.leadicon.ruleengine.service;

import com.leadicon.ruleengine.model.Transaction;
import org.springframework.stereotype.Service;

import javax.script.*;
import java.util.ArrayList;
import java.util.List;

@Service
public class RuleService {

    private final List<String> rules = new ArrayList<>();
    private final ScriptEngine engine =
            new ScriptEngineManager().getEngineByName("nashorn");


    public void addRules(List<String> newRules) {
        rules.addAll(newRules);
    }

    public List<String> getRules() {
        return rules;
    }

    public List<Transaction> evaluate(List<Transaction> transactions) {
        List<Transaction> matched = new ArrayList<>();

        for (Transaction tx : transactions) {
            for (String rule : rules) {
                try {
                    Bindings bindings = engine.createBindings();
                    bindings.put("amount", tx.getAmount());
                    bindings.put("type", tx.getType());
                    bindings.put("category", tx.getCategory());

                    Object result = engine.eval(rule, bindings);

                    if (result instanceof Boolean && (Boolean) result) {
                        matched.add(tx);
                        break;
                    }
                } catch (Exception e) {
                    throw new RuntimeException("Invalid rule: " + rule);
                }
            }
        }
        return matched;
    }
}