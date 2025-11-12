package com.taxiflash.driver.infra;

import org.springframework.data.jpa.repository.JpaRepository;
import com.taxiflash.driver.domain.Driver;

public interface DriverRepository extends JpaRepository<Driver, String> {
}
