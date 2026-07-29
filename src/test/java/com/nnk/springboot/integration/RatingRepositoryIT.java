package com.nnk.springboot.integration;

import com.nnk.springboot.domain.Rating;
import com.nnk.springboot.repositories.RatingRepository;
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
class RatingRepositoryIT {

    @Autowired
    private RatingRepository ratingRepository;

    private Rating rating;


    @BeforeEach
    void setUp() {

        ratingRepository.deleteAll();

        rating = new Rating();
        rating.setOrderNumber(20);
        rating.setMoodysRating("5");
    }


    @Test
    void shouldSaveRating() {

        // GIVEN

        // WHEN
        Rating savedRating = ratingRepository.save(rating);

        // THEN
        assertNotNull(savedRating.getRatingId());
        assertEquals(20, savedRating.getOrderNumber());
        assertEquals("5", savedRating.getMoodysRating());
    }

    @Test
    void shouldFindRatingById() {

        // GIVEN
        Rating savedRating = ratingRepository.save(rating);

        // WHEN
        Optional<Rating> result = ratingRepository.findById(savedRating.getRatingId());

        // THEN
        assertTrue(result.isPresent());
        assertEquals(result.get().getRatingId(), savedRating.getRatingId());
    }

    @Test
    void shouldReturnAll() {

        // GIVEN
        Rating secondRating = new Rating();
        secondRating.setOrderNumber(30);
        secondRating.setMoodysRating("4");

        ratingRepository.saveAll(List.of(rating, secondRating));

        // WHEN
        List<Rating> resultsList = ratingRepository.findAll();

        // THEN
        assertEquals(2, resultsList.size());
    }

    @Test
    void shouldUpdateRating() {

        // GIVEN
        Rating savedRating = ratingRepository.save(rating);

        savedRating.setOrderNumber(30);
        savedRating.setMoodysRating("4");

        // WHEN
        ratingRepository.save(savedRating);

        Rating updatedRating = ratingRepository
                .findById(savedRating.getRatingId())
                .orElseThrow();

        // THEN
        assertEquals(30, updatedRating.getOrderNumber());
        assertEquals("4", updatedRating.getMoodysRating());
    }

    @Test
    void shouldDeleteRating() {

        // GIVEN
        Rating savedRating = ratingRepository.save(rating);
        Integer id = savedRating.getRatingId();
        assertTrue(ratingRepository.existsById(id));

        // WHEN
        ratingRepository.deleteById(id);

        // THEN
        assertFalse(ratingRepository.existsById(id));
    }
}