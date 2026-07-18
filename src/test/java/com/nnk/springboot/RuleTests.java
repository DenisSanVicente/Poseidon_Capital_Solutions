package com.nnk.springboot;

import com.nnk.springboot.domain.RuleName;
import com.nnk.springboot.repositories.RuleNameRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class RuleTests {

    @Autowired
    private RuleNameRepository ruleNameRepository;

    @Test
    void ruleTest() {
        RuleName rule = new RuleName(
                "Rule Name",
                "Description",
                "Json",
                "Template",
                "SQL",
                "SQL Part"
        );

        // Save
        rule = ruleNameRepository.save(rule);

        assertNotNull(rule.getId());
        assertEquals("Rule Name", rule.getName());

        // Update
        rule.setName("Rule Name Update");
        rule = ruleNameRepository.save(rule);

        assertEquals("Rule Name Update", rule.getName());

        // Find
        List<RuleName> listResult = ruleNameRepository.findAll();

        assertFalse(listResult.isEmpty());

        // Delete
        Integer id = rule.getId();
        ruleNameRepository.delete(rule);

        Optional<RuleName> deletedRule = ruleNameRepository.findById(id);

        assertFalse(deletedRule.isPresent());
    }
}