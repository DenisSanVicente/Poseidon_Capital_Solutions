package com.nnk.springboot.integration;

import com.nnk.springboot.domain.Trade;
import com.nnk.springboot.repositories.TradeRepository;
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
class TradeRepositoryIT {

    @Autowired
    private TradeRepository tradeRepository;

    private Trade trade;

    @BeforeEach
    void setUp() {

        trade = new Trade();
        trade.setAccount("Trade Account");
        trade.setType("Trade Type");
    }

    @Test
    void shouldSaveTrade() {

        // GIVEN

        // WHEN
        Trade savedTrade = tradeRepository.save(trade);

        // THEN
        assertNotNull(savedTrade.getTradeId());
        assertEquals("Trade Account", savedTrade.getAccount());
        assertEquals("Trade Type", savedTrade.getType());
    }

    @Test
    void shouldFindTradeById() {

        // GIVEN
        Trade savedTrade = tradeRepository.save(trade);
        Integer id = savedTrade.getTradeId();

        // WHEN
        Optional<Trade> result = tradeRepository.findById(id);

        // THEN
        assertTrue(result.isPresent());
        assertEquals(savedTrade.getTradeId(), result.get().getTradeId());
    }

    @Test
    void shouldReturnAllTrades() {

        // GIVEN
        Trade secondTrade = new Trade();
        secondTrade.setAccount("Account Test");
        secondTrade.setType("Type test");

        tradeRepository.saveAll(List.of(trade, secondTrade));

        // WHEN
        List<Trade> resultsList = tradeRepository.findAll();

        // THEN
        assertEquals(2, resultsList.size());
    }

    @Test
    void shouldUpdateTrade() {

        // GIVEN
        Trade savedTrade = tradeRepository.save(trade);

        savedTrade.setAccount("Account test");
        savedTrade.setType("Type test");

        // WHEN
        tradeRepository.save(savedTrade);

        Trade updatedTrade = tradeRepository
                .findById(savedTrade.getTradeId())
                .orElseThrow();

        // THEN
        assertEquals("Account test", updatedTrade.getAccount());
        assertEquals("Type test", updatedTrade.getType());
    }

    @Test
    void shouldDeleteTrade() {

        // GIVEN
        Trade savedTrade = tradeRepository.save(trade);
        Integer id = savedTrade.getTradeId();
        assertTrue(tradeRepository.existsById(id));

        // WHEN
        tradeRepository.deleteById(id);

        // THEN
        assertFalse(tradeRepository.existsById(id));
    }
}