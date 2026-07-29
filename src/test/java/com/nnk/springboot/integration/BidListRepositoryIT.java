package com.nnk.springboot.integration;

import com.nnk.springboot.domain.BidList;
import com.nnk.springboot.repositories.BidListRepository;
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
class BidListRepositoryIT {

    @Autowired
    private BidListRepository bidListRepository;

    private BidList bidList;

    @BeforeEach
    void setUp() {
        bidList = new BidList();
        bidList.setAccount("Account Test");
        bidList.setType("Type Test");
        bidList.setBidQuantity(10d);
    }

    @Test
    void shouldSaveBidList() {

        // WHEN
        BidList savedBidList = bidListRepository.save(bidList);

        // THEN
        assertNotNull(savedBidList.getBidListId());
        assertEquals("Account Test", savedBidList.getAccount());
        assertEquals("Type Test", savedBidList.getType());
        assertEquals(10d, savedBidList.getBidQuantity());
    }

    @Test
    void shouldFindBidListById() {

        // GIVEN
        BidList savedBidList = bidListRepository.save(bidList);

        // WHEN
        Optional<BidList> result =
                bidListRepository.findById(savedBidList.getBidListId());

        // THEN
        assertTrue(result.isPresent());
        assertEquals(
                savedBidList.getBidListId(),
                result.get().getBidListId()
        );
    }

    @Test
    void shouldReturnAllBidList() {

        // GIVEN
        BidList secondBidList = new BidList();
        secondBidList.setAccount("Second Account");
        secondBidList.setType("Second Type");
        secondBidList.setBidQuantity(20d);

        bidListRepository.saveAll(
                List.of(bidList, secondBidList)
        );

        // WHEN
        List<BidList> result = bidListRepository.findAll();

        // THEN
        assertEquals(2, result.size());
    }

    @Test
    void shouldUpdateBidList() {

        // GIVEN
        BidList savedBidList =
                bidListRepository.save(bidList);

        savedBidList.setType("Update test");
        savedBidList.setAccount("Update account test");

        // WHEN
        bidListRepository.save(savedBidList);

        BidList updatedBidList =
                bidListRepository.findById(
                        savedBidList.getBidListId()
                ).orElseThrow();

        // THEN
        assertEquals(
                "Update test",
                updatedBidList.getType()
        );

        assertEquals(
                "Update account test",
                updatedBidList.getAccount()
        );
    }

    @Test
    void shouldDeleteBidList() {

        // GIVEN
        BidList savedBidList =
                bidListRepository.save(bidList);

        Integer id = savedBidList.getBidListId();

        assertTrue(bidListRepository.existsById(id));

        // WHEN
        bidListRepository.deleteById(id);

        // THEN
        assertFalse(bidListRepository.existsById(id));
    }

    @Test
    void BidListTest() {

        // SAVE
        bidListRepository.save(bidList);

        assertTrue(bidListRepository.existsById(bidList.getBidListId()));
        assertEquals(10d, bidList.getBidQuantity());

        // UPDATE
        bidList.setAccount("Complete test");

        bidListRepository.save(bidList);
        assertEquals("Complete test", bidList.getAccount());

        // FIND
        List<BidList> resultsList = bidListRepository.findAll();
        assertFalse(resultsList.isEmpty());

        // DELETE
        Integer id = bidList.getBidListId();
        bidListRepository.deleteById(id);
        Optional<BidList> deletedBidList = bidListRepository.findById(id);
        assertTrue(deletedBidList.isEmpty());
    }
}