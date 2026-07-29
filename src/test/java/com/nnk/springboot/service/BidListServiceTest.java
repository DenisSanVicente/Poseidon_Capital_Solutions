package com.nnk.springboot.service;

import com.nnk.springboot.domain.BidList;
import com.nnk.springboot.repositories.BidListRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BidListServiceTest {

    @Mock
    private BidListRepository bidListRepository;

    @InjectMocks
    private BidListService bidListService;

    private BidList bidList;

    @BeforeEach
    void setUp() {

        bidList = new BidList();

        bidList.setBidListId(1);
        bidList.setAccount("Account Test");
        bidList.setType("Type Test");
    }

    @Test
    void shouldSaveBidList() {

        // GIVEN
        when(bidListRepository.save(bidList))
                .thenReturn(bidList);

        // WHEN
        BidList result = bidListService.save(bidList);

        // THEN
        assertEquals(bidList, result);
        verify(bidListRepository).save(bidList);
    }

    @Test
    void shouldFindBidListById() {

        // GIVEN
        when(bidListRepository.findById(1))
                .thenReturn(Optional.of(bidList));

        // WHEN
        BidList result = bidListService.findById(
                bidList.getBidListId()
        );

        // THEN
        assertEquals(bidList, result);
        verify(bidListRepository).findById(1);
    }

    @Test
    void shouldThrowExceptionWhenBidListNotFound() {

        // GIVEN
        when(bidListRepository.findById(99))
                .thenReturn(Optional.empty());

        // WHEN
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> bidListService.findById(99)
        );

        // THEN
        assertEquals(
                "Invalid Bid Id: 99",
                exception.getMessage()
        );

        verify(bidListRepository).findById(99);
    }

    @Test
    void shouldFindAllBidLists() {

        // GIVEN
        BidList secondBidList = new BidList();
        secondBidList.setBidListId(2);
        secondBidList.setAccount("Second Account Test");
        secondBidList.setType("Second Type Test");
        secondBidList.setBidQuantity(20d);

        when(bidListRepository.findAll())
                .thenReturn(List.of(bidList, secondBidList));

        // WHEN
        List<BidList> resultsList = bidListService.findAll();

        // THEN
        assertEquals(2, resultsList.size());
        assertEquals(bidList, resultsList.get(0));
        assertEquals(secondBidList, resultsList.get(1));

        verify(bidListRepository).findAll();
    }

    @Test
    void shouldDeleteBidListById() {

        // WHEN
        bidListService.deleteById(
                bidList.getBidListId()
        );

        // THEN
        verify(bidListRepository)
                .deleteById(bidList.getBidListId());
    }
}