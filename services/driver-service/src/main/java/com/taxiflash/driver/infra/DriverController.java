package com.taxiflash.driver.infra;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
import com.taxiflash.driver.domain.Driver;

@RestController
public class DriverController {
  private final DriverRepository repo;
  public DriverController(DriverRepository repo) { this.repo = repo; }
  @GetMapping("/drivers")
  public List<Driver> list() { return repo.findAll(); }
}
