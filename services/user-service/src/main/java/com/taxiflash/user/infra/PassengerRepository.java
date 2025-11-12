package com.taxiflash.user.infra;

import org.springframework.data.jpa.repository.JpaRepository;
import com.taxiflash.user.domain.Passenger;

public interface PassengerRepository extends JpaRepository<Passenger, String> {
}
