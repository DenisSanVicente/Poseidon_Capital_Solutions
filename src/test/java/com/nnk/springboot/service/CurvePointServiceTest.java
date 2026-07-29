package com.nnk.springboot.service;

import com.nnk.springboot.domain.CurvePoint;
import com.nnk.springboot.repositories.CurvePointRepository;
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
public class CurvePointServiceTest {

    @Mock
    private CurvePointRepository curvePointRepository;

    @InjectMocks
    private CurvePointService curvePointService;

    private CurvePoint curvePoint;

    @BeforeEach
    void setUp() {

        curvePoint = new CurvePoint();

        curvePoint.setCurvePointId(1);
        curvePoint.setCurveId(10);
        curvePoint.setValue(10d);
        curvePoint.setTerm(30d);
    }


    @Test
    void shouldSaveCurvePoint() {

        // GIVEN
        when(curvePointRepository.save(curvePoint))
                .thenReturn(curvePoint);

        // WHEN
        CurvePoint result = curvePointService.save(curvePoint);

        // THEN
        assertEquals(curvePoint, result);
        verify(curvePointRepository).save(curvePoint);
    }

    @Test
    void shouldFindAllCurvePoints() {

        // GIVEN
        CurvePoint secondCurvePoint = new CurvePoint();
        secondCurvePoint.setCurvePointId(2);
        secondCurvePoint.setCurveId(20);
        secondCurvePoint.setValue(20d);
        secondCurvePoint.setTerm(50d);

        when(curvePointRepository.findAll())
                .thenReturn(List.of(curvePoint, secondCurvePoint));

        // WHEN
        List<CurvePoint> result = curvePointService.findAll();

        // THEN
        assertEquals(2, result.size());
        verify(curvePointRepository).findAll();
    }

    @Test
    void shouldFindCurvePointById() {

        // GIVEN
        when(curvePointRepository.findById(1)).thenReturn(Optional.of(curvePoint));

        // WHEN
        CurvePoint result = curvePointService.findById(curvePoint.getCurvePointId());

        // THEN
        assertEquals(1, result.getCurvePointId());
        verify(curvePointRepository).findById(1);
    }

    @Test
    void shouldThrowExceptionWhenCurvePointNotFound() {

        // GIVEN
        when(curvePointRepository.findById(99))
                .thenReturn(Optional.empty());

        // WHEN
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> curvePointService.findById(99)
        );

        // THEN
        assertEquals(
                "Invalid CurvePoint Id : 99",
                exception.getMessage()
        );

        verify(curvePointRepository).findById(99);
    }

    @Test
    void shouldDeleteCurvePointById() {

        // WHEN
        curvePointService.deleteById(curvePoint.getCurvePointId());

        // THEN
        verify(curvePointRepository)
                .deleteById(curvePoint.getCurvePointId());
    }
}
