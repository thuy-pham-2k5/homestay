package com.example.homestay.service;

import com.example.homestay.model.City;
import com.example.homestay.repository.CityRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CityService {
    private final CityRepo cityRepo;
    public List<City> findAll() {
        return cityRepo.findAll();
    }
}
