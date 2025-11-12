package com.taxiflash.trip.infra;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
import com.taxiflash.trip.domain.Trip;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.taxiflash.trip.infra.TripRepository;

@RestController
public class TripController {
  private final TripRepository repo;
  public TripController(TripRepository repo) { this.repo = repo; }
  @GetMapping("/trips")
  public List<Trip> list() { return repo.findAll(); }
  @PostMapping("/trips")
  public Trip create(@RequestBody Trip t) { return repo.save(t); }
}
