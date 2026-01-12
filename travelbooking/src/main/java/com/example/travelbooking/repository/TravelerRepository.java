package com.example.travelbooking.repository;

import com.example.travelbooking.entity.Traveler;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface TravelerRepository extends JpaRepository<Traveler, Long> {}
