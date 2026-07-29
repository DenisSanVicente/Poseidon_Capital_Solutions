package com.nnk.springboot.service;

import com.nnk.springboot.domain.Trade;
import com.nnk.springboot.repositories.TradeRepository;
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
public class TradeServiceTest {

    @Mock
    private TradeRepository tradeRepository;

    @InjectMocks
    private TradeService tradeService;

    private Trade trade;


    @BeforeEach
    void setUp() {

        trade = new Trade();

        trade.setTradeId(1);
        trade.setAccount("Account");
        trade.setType("Type");
    }


    @Test
    void shouldSaveTrade() {

        // GIVEN
        when(tradeRepository.save(trade)).thenReturn(trade);

        // WHEN
        Trade result = tradeService.save(trade);

        // THEN
        assertEquals(trade, result);
        verify(tradeRepository).save(trade);
    }

    @Test
    void shouldFindTradeById() {

        // GIVEN
        when(tradeRepository.findById(1)).thenReturn(Optional.of(trade));

        // WHEN
        Trade result = tradeService.findById(
                trade.getTradeId()
        );

        // THEN
        assertEquals(trade, result);
        verify(tradeRepository).findById(1);
    }

    @Test
    void shouldThrowExceptionWhenTradeIdNotFound() {

        // GIVEN
        when(tradeRepository.findById(99)).thenReturn(Optional.empty());

        // WHEN
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> tradeService.findById(99)
        );

        // THEN
        assertEquals("Invalid TradeId : 99",
                exception.getMessage()
        );

        verify(tradeRepository).findById(99);
    }

    @Test
    void shouldFindAllTrades() {

        // GIVEN
        Trade secondTrade = new Trade();
        secondTrade.setTradeId(2);
        secondTrade.setAccount("Account Test");
        secondTrade.setType("Type Test");

        when(tradeRepository.findAll())
                .thenReturn(List.of(trade, secondTrade));

        // WHEN
        List<Trade> resultsList = tradeService.findAll();

        // THEN
        assertEquals(2, resultsList.size());
        assertEquals(trade, resultsList.get(0));
        assertEquals(secondTrade, resultsList.get(1));
        verify(tradeRepository).findAll();
    }

    @Test
    void shouldDeleteTradeById() {

        // GIVEN

        // WHEN
        tradeService.deleteById(trade.getTradeId());

        // THEN
        verify(tradeRepository).deleteById(trade.getTradeId());
    }
}
