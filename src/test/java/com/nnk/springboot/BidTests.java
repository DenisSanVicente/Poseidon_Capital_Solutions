package com.nnk.springboot;

import com.nnk.springboot.domain.BidList;
import com.nnk.springboot.repositories.BidListRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class BidTests {

    @Autowired
    private BidListRepository bidListRepository;

    @Test
    void bidTest() {

        BidList bid = new BidList();
        bid.setAccount("Account Test");
        bid.setType("Type Test");
        bid.setBidQuantity(10d);

        // Save
        bid = bidListRepository.save(bid);

        assertNotNull(bid.getBidListId());
        assertEquals("Account Test", bid.getAccount());

        // Update
        bid.setBidQuantity(20d);
        bid = bidListRepository.save(bid);

        assertEquals(20d, bid.getBidQuantity());

        // Find
        List<BidList> listResult = bidListRepository.findAll();

        assertFalse(listResult.isEmpty());

        // Delete
        Integer id = bid.getBidListId();
        bidListRepository.delete(bid);

        Optional<BidList> deletedBid = bidListRepository.findById(id);

        assertFalse(deletedBid.isPresent());
    }
}