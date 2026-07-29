package com.nnk.springboot.integration;

import com.nnk.springboot.domain.RuleName;
import com.nnk.springboot.repositories.RuleNameRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class RuleNameRepositoryIT {

    @Autowired
    private RuleNameRepository ruleNameRepository;

    private RuleName ruleName;

    @BeforeEach
    void setUp() {
        ruleNameRepository.deleteAll();

        ruleName = new RuleName();
        ruleName.setDescription("Description");
        ruleName.setJson("Json");
    }

    @Test
    void shouldSaveRuleName() {

        // WHEN
        RuleName savedRuleName = ruleNameRepository.save(ruleName);

        // THEN
        assertNotNull(savedRuleName.getRuleNameId());
        assertEquals("Description", savedRuleName.getDescription());
        assertEquals("Json", savedRuleName.getJson());
    }

    @Test
    void shouldFindRuleNameById() {

        // GIVEN
        RuleName savedRuleName = ruleNameRepository.save(ruleName);

        // WHEN
        Optional<RuleName> result =
                ruleNameRepository.findById(savedRuleName.getRuleNameId());

        // THEN
        assertTrue(result.isPresent());
        assertEquals(
                savedRuleName.getRuleNameId(),
                result.get().getRuleNameId()
        );
    }

    @Test
    void shouldReturnAllRuleNames() {

        // GIVEN
        RuleName secondRuleName = new RuleName();
        secondRuleName.setDescription("Description Test");
        secondRuleName.setJson("Json test");

        ruleNameRepository.saveAll(
                List.of(ruleName, secondRuleName)
        );

        // WHEN
        List<RuleName> result = ruleNameRepository.findAll();

        // THEN
        assertEquals(2, result.size());
    }

    @Test
    void shouldUpdateRuleName() {

        // GIVEN
        RuleName savedRuleName = ruleNameRepository.save(ruleName);

        savedRuleName.setDescription("Description test");
        savedRuleName.setJson("Json test");

        // WHEN
        ruleNameRepository.save(savedRuleName);

        RuleName updatedRuleName =
                ruleNameRepository
                        .findById(savedRuleName.getRuleNameId())
                        .orElseThrow();

        // THEN
        assertEquals(
                "Description test",
                updatedRuleName.getDescription()
        );
        assertEquals(
                "Json test",
                updatedRuleName.getJson()
        );
    }

    @Test
    void shouldDeleteRuleName() {

        // GIVEN
        RuleName savedRuleName = ruleNameRepository.save(ruleName);

        Integer id = savedRuleName.getRuleNameId();

        assertTrue(ruleNameRepository.existsById(id));

        // WHEN
        ruleNameRepository.deleteById(id);

        // THEN
        assertFalse(ruleNameRepository.existsById(id));
    }
}