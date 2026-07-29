package com.nnk.springboot.integration;

import com.nnk.springboot.domain.CurvePoint;
import com.nnk.springboot.repositories.CurvePointRepository;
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
class CurvePointRepositoryIT {

    @Autowired
    private CurvePointRepository curvePointRepository;

    private CurvePoint curvePoint;

    @BeforeEach
    void setUp() {

        curvePointRepository.deleteAll();

        curvePoint = new CurvePoint();
        curvePoint.setCurveId(10);
        curvePoint.setTerm(10d);
        curvePoint.setValue(30d);
    }

    @Test
    void shouldSaveCurvePoint() {

        // WHEN
        CurvePoint savedCurvePoint = curvePointRepository.save(curvePoint);

        // THEN
        assertNotNull(savedCurvePoint.getCurvePointId());
        assertEquals(10, savedCurvePoint.getCurveId());
        assertEquals(10d, savedCurvePoint.getTerm());
        assertEquals(30d, savedCurvePoint.getValue());
    }


    @Test
    void shouldFindCurvePointById() {

        // GIVEN
        CurvePoint savedCurvePoint = curvePointRepository.save(curvePoint);

        // WHEN
        Optional<CurvePoint> result = curvePointRepository.findById(savedCurvePoint.getCurvePointId());

        // THEN
        assertTrue(result.isPresent());
        assertEquals(savedCurvePoint.getCurvePointId(), result.get().getCurvePointId());
    }


    @Test
    void returnAllCurvePoints() {

        // GIVEN
        CurvePoint secondCurvePoint = new CurvePoint();
        secondCurvePoint.setCurveId(20);
        secondCurvePoint.setTerm(20d);
        secondCurvePoint.setValue(40d);

        curvePointRepository.saveAll(List.of(curvePoint, secondCurvePoint));

        // WHEN
        List<CurvePoint> result = curvePointRepository.findAll();

        // THEN
        assertEquals(2, result.size());
    }



    @Test
    void shouldUpdateCurvePoint() {

        // GIVEN
        CurvePoint savedCurvePoint = curvePointRepository.save(curvePoint);

        savedCurvePoint.setCurveId(50);
        savedCurvePoint.setValue(30d);
        savedCurvePoint.setTerm(50d);

        // WHEN
        CurvePoint updatedCurvePoint = curvePointRepository.save(savedCurvePoint);

        // THEN
        assertEquals(50, updatedCurvePoint.getCurveId());
        assertEquals(30d, updatedCurvePoint.getValue());
        assertEquals(50d, updatedCurvePoint.getTerm());
    }


    @Test
    void shouldDeleteCurvePoint() {

        // GIVEN
        CurvePoint savedCurvePoint =
                curvePointRepository.save(curvePoint);

        Integer id = savedCurvePoint.getCurvePointId();

        assertTrue(curvePointRepository.existsById(id));

        // WHEN
        curvePointRepository.deleteById(id);

        // THEN
        assertFalse(curvePointRepository.existsById(id));
    }
}