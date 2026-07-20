package com.nnk.springboot.service;

import com.nnk.springboot.domain.BidList;
import com.nnk.springboot.repositories.BidListRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BidListService {

    private final BidListRepository bidListRepository;

    public BidListService(BidListRepository bidListRepository) {
        this.bidListRepository = bidListRepository;
    }

    public List<BidList> findAll() {
        return bidListRepository.findAll();
    }

    public BidList findById(Integer bidListId) {
        return bidListRepository.findById(bidListId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Invalid Bid Id: " + bidListId
                        )
                );
    }

    public BidList save(BidList bidList) {
        return bidListRepository.save(bidList);
    }

    public void deleteById(Integer bidListId) {
        bidListRepository.deleteById(bidListId);
    }
}