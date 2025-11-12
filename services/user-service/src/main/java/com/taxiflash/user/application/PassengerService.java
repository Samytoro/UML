package com.taxiflash.user.application;

import org.springframework.stereotype.Service;
import java.util.List;
import com.taxiflash.user.infra.PassengerRepository;
import com.taxiflash.user.domain.Passenger;

@Service
public class PassengerService {
  private final PassengerRepository repo;
  public PassengerService(PassengerRepository repo) { this.repo = repo; }
  public List<Passenger> list() { return repo.findAll(); }
  public Passenger create(Passenger p) { return repo.save(p); }
}
