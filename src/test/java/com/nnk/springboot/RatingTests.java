package com.nnk.springboot;

import com.nnk.springboot.domain.Rating;
import com.nnk.springboot.repositories.RatingRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class RatingTests {

    @Autowired
    private RatingRepository ratingRepository;

    @Test
    void ratingTest() {
        Rating rating = new Rating("Moodys Rating", "Sand PRating", "Fitch Rating", 10);

        // Save
        rating = ratingRepository.save(rating);

        assertNotNull(rating.getId());
        assertEquals(10, rating.getOrderNumber());

        // Update
        rating.setOrderNumber(20);
        rating = ratingRepository.save(rating);

        assertEquals(20, rating.getOrderNumber());

        // Find
        List<Rating> listResult = ratingRepository.findAll();

        assertFalse(listResult.isEmpty());

        // Delete
        Integer id = rating.getId();
        ratingRepository.delete(rating);

        Optional<Rating> deletedRating = ratingRepository.findById(id);

        assertFalse(deletedRating.isPresent());
    }
}