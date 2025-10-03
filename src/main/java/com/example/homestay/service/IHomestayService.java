package com.example.homestay.service;

import com.example.homestay.model.Homestay;

import java.util.List;
import java.util.Optional;

public interface IHomestayService {
    List<Homestay> findAll();
    Optional<Homestay> findById(Long id);
    Homestay save(Homestay homestay);
    void deleteById(Long id);
    List<Homestay> findByCityId(Long cityId);
}

