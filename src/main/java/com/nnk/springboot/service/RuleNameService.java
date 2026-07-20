package com.nnk.springboot.service;

import com.nnk.springboot.domain.RuleName;
import com.nnk.springboot.repositories.RuleNameRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RuleNameService {

    private RuleNameRepository ruleNameRepository;


    public RuleNameService(RuleNameRepository ruleNameRepository) {
        this.ruleNameRepository = ruleNameRepository;
    }


    public List<RuleName> findAll() {
        return ruleNameRepository.findAll();
    }


    public RuleName findById(Integer ruleNameId) {
        return ruleNameRepository.findById(ruleNameId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Invalid RuleName Id : " + ruleNameId
                        ));
    }


    public RuleName save(RuleName ruleName) {
        return ruleNameRepository.save(ruleName);
    }


    public void deleteById(Integer ruleNameId) {
        ruleNameRepository.deleteById(ruleNameId);
    }
}
