package com.nnk.springboot.service;

import com.nnk.springboot.domain.Trade;
import com.nnk.springboot.repositories.TradeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TradeService {

    private final TradeRepository tradeRepository;


    public TradeService(TradeRepository tradeRepository) {
        this.tradeRepository = tradeRepository;
    }


    public List<Trade> findAll() {
        return tradeRepository.findAll();
    }


    public Trade findById(Integer tradeId) {
        return tradeRepository.findById(tradeId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Invalid TradeId : " + tradeId
                        ));
    }


    public Trade save(Trade trade) {
        return tradeRepository.save(trade);
    }


    public void deleteById(Integer tradeId) {
        tradeRepository.deleteById(tradeId);
    }
}
