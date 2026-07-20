package com.nnk.springboot.service;

import com.nnk.springboot.domain.CurvePoint;
import com.nnk.springboot.repositories.CurvePointRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class CurvePointService {
    
    private final CurvePointRepository curvePointRepository;

    public CurvePointService(CurvePointRepository curvePointRepository) {
        this.curvePointRepository = curvePointRepository;
    }

    public List<CurvePoint> findAll() {
        return curvePointRepository.findAll();
    }
    
    public CurvePoint findById(Integer curvePointId) {
        return curvePointRepository.findById(curvePointId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Invalid CurvePoint Id : " + curvePointId
                        )
                );
    }

    public CurvePoint save(CurvePoint curvePoint) {
        return curvePointRepository.save(curvePoint);
    }

    public void deleteById(Integer curvePointId) {
        curvePointRepository.deleteById(curvePointId);
    }
}
