package com.taxiflash.user.infra;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.List;
import com.taxiflash.user.domain.Passenger;
import com.taxiflash.user.application.PassengerService;

@RestController
public class PassengerController {
  private final PassengerService service;
  public PassengerController(PassengerService service) { this.service = service; }
  @GetMapping("/passengers")
  public List<Passenger> list() { return service.list(); }
  @PostMapping("/passengers")
  public Passenger create(@RequestBody Passenger p) { return service.create(p); }
}
