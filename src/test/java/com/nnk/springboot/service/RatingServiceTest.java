package com.nnk.springboot.service;

import com.nnk.springboot.domain.Rating;
import com.nnk.springboot.repositories.RatingRepository;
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
public class RatingServiceTest {

    @Mock
    private RatingRepository ratingRepository;

    @InjectMocks
    private RatingService ratingService;

    private Rating rating;


    @BeforeEach
    void setUp() {

        rating = new Rating();

        rating.setRatingId(1);
        rating.setOrderNumber(3);
        rating.setMoodysRating("5");
    }

    @Test
    void shouldSaveRating() {

        // GIVEN
        when(ratingRepository.save(rating)).thenReturn(rating);

        // WHEN
        Rating result = ratingService.save(rating);

        // THEN
        assertEquals(rating, result);
        verify(ratingRepository).save(rating);
    }

    @Test
    void shouldFindRatingById() {

        // GIVEN
        when(ratingRepository.findById(1)).thenReturn(Optional.of(rating));

        // WHEN
        Rating result = ratingService.findById(rating.getRatingId());

        // THEN
        assertEquals(rating, result);
        verify(ratingRepository).findById(1);
    }

    @Test
    void shouldThrowExceptionWhenRatingNotFound() {

        // GIVEN
        when(ratingRepository.findById(99)).thenReturn(Optional.empty());

        // WHEN
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> ratingService.findById(99)
        );

        // THEN
        assertEquals(
                "Invalid Rating id : 99",
                exception.getMessage()
        );

        verify(ratingRepository).findById(99);
    }

    @Test
    void shouldFindAllRatings() {

        // GIVEN
        Rating secondRating = new Rating();
        secondRating.setRatingId(2);
        secondRating.setOrderNumber(4);
        secondRating.setMoodysRating("4");

        when(ratingRepository.findAll())
                .thenReturn(List.of(rating, secondRating));

        // WHEN
        List<Rating> resultsList = ratingService.findAll();

        // THEN
        assertEquals(2, resultsList.size());
        assertEquals(rating, resultsList.get(0));
        assertEquals(secondRating, resultsList.get(1));

        verify(ratingRepository).findAll();
    }

    @Test
    void shouldDeleteRatingById() {

        // WHEN
        ratingService.deleteById(rating.getRatingId());

        // THEN
        verify(ratingRepository)
                .deleteById(rating.getRatingId());
    }
}
