package com.example.homestay.repository;

import com.example.homestay.model.Homestay;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HomestayRepo extends JpaRepository<Homestay, Long> {
    List<Homestay> findByCity_Id(Long cityId);
}
