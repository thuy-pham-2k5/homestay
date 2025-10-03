package com.example.homestay.service;

import com.example.homestay.model.Homestay;
import com.example.homestay.repository.HomestayRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class HomestayService implements IHomestayService {
    private final HomestayRepo homestayRepo;

    @Override
    public List<Homestay> findAll() {
        return homestayRepo.findAll();
    }

    @Override
    public Optional<Homestay> findById(Long id) {
        return homestayRepo.findById(id);
    }

    @Override
    public Homestay save(Homestay homestay) {
        return homestayRepo.save(homestay);
    }

    @Override
    public void deleteById(Long id) {
        homestayRepo.deleteById(id);
    }

    @Override
    public List<Homestay> findByCityId(Long cityId) {
        return homestayRepo.findByCity_Id(cityId);
    }
}
