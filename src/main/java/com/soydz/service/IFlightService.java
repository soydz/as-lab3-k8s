package com.soydz.service;

import com.soydz.model.Flight;

import java.util.List;
import java.util.Optional;

public interface IFlightService {

    Flight save(Flight flight);

    void deleteById(Long idFlight);

    Iterable<Flight> getAll();

    Optional<Flight> getById(Long idFlight);

    Flight update(Flight flight);

    List<Flight> getBestFlight();

    boolean existsById(Long id);
}
