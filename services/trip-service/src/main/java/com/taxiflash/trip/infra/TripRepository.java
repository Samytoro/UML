package com.taxiflash.trip.infra;

import org.springframework.data.jpa.repository.JpaRepository;
import com.taxiflash.trip.domain.Trip;

public interface TripRepository extends JpaRepository<Trip, String> {
}
