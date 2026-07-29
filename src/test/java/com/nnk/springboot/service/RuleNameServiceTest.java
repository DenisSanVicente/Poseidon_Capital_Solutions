package com.nnk.springboot.service;

import com.nnk.springboot.domain.RuleName;
import com.nnk.springboot.repositories.RuleNameRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class RuleNameServiceTest {

    @Mock
    private RuleNameRepository ruleNameRepository;

    @InjectMocks
    private RuleNameService ruleNameService;

    private RuleName ruleName;

    @BeforeEach
    void setUp() {

        ruleName = new RuleName();

        ruleName.setRuleNameId(1);
        ruleName.setName("Name");
        ruleName.setDescription("Description");
        ruleName.setJson("JSON");
    }

    @Test
    void shouldSaveRuleName() {

        // GIVEN
        when(ruleNameRepository.save(ruleName)).thenReturn(ruleName);

        // WHEN
        RuleName result = ruleNameService.save(ruleName);

        // THEN
        assertEquals(ruleName, result);
        verify(ruleNameRepository).save(ruleName);
    }

    @Test
    void shouldFindRuleNameById() {

        // GIVEN
        when(ruleNameRepository.findById(1)).thenReturn(Optional.of(ruleName));

        // WHEN
        RuleName result = ruleNameService.findById(ruleName.getRuleNameId());

        // THEN
        assertEquals(ruleName, result);
        verify(ruleNameRepository).findById(1);
    }

    @Test
    void shouldThrowExceptionWhenRuleNameNotFound() {

        // GIVEN
        when(ruleNameRepository.findById(99)).thenReturn(Optional.empty());

        // WHEN
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> ruleNameService.findById(99)
        );

        // THEN
        assertEquals(
                "Invalid RuleName Id : 99",
                exception.getMessage()
        );
        verify(ruleNameRepository).findById(99);
    }

    @Test
    void shouldFindAllRuleName() {

        // GIVEN
        RuleName secondRuleName = new RuleName();
        secondRuleName.setRuleNameId(2);
        secondRuleName.setName("Test Name");
        secondRuleName.setDescription("Description Test");
        secondRuleName.setJson("JSON Test");

        when(ruleNameRepository.findAll()).thenReturn(List.of(ruleName, secondRuleName));

        // WHEN
        List<RuleName> resultsList = ruleNameService.findAll();

        // THEN
        assertEquals(2, resultsList.size());
        assertEquals(ruleName, resultsList.get(0));
        assertEquals(secondRuleName, resultsList.get(1));
        verify(ruleNameRepository).findAll();
    }

    @Test
    void shouldDeleteRuleNameById() {

        // GIVEN

        // WHEN
        ruleNameService.deleteById(ruleName.getRuleNameId());

        // THEN
        verify(ruleNameRepository).deleteById(ruleName.getRuleNameId());
    }
}
