package com.soydz.controller;

import com.soydz.exception.DataNotFoundException;
import com.soydz.exception.InvalidPassengerRatingException;
import com.soydz.model.Flight;
import com.soydz.service.IFlightService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/flight/v1/")
@CrossOrigin("*")
public class FlightController {

    private final IFlightService flightService;

    public FlightController(IFlightService flightService) {
        this.flightService = flightService;
    }

    @PostMapping("/save")
    public ResponseEntity<Flight> save(@RequestBody Flight flight) {
        if (flight.getPassengerRating() < 1 || flight.getPassengerRating() > 5) {
            throw new InvalidPassengerRatingException("Rating invalido");
        }
        Flight savedFlight = flightService.save(flight);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(savedFlight.getId())
                .toUri();

        return ResponseEntity.created(location).body(savedFlight);
    }

    @GetMapping
    public ResponseEntity<Iterable<Flight>> getAll() {
        return ResponseEntity.ok(flightService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Flight> getById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(flightService.getById(id).orElseThrow(() -> new DataNotFoundException("Vuelo no encontrado")));
    }

    @PutMapping
    public ResponseEntity<Flight> update(@RequestBody Flight flight) {
        if (flight.getPassengerRating() < 1 || flight.getPassengerRating() > 5) {
            throw new InvalidPassengerRatingException("Rating invalido");
        }
        Flight updateFlight = flightService.update(flight);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(updateFlight.getId())
                .toUri();

        return ResponseEntity.created(location).body(updateFlight);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteById(@PathVariable("id") Long id) {
        if (!flightService.existsById(id)) {
            return   ResponseEntity.notFound().build();
        }

        flightService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/bestFlight")
    public ResponseEntity<List<Flight>> getBestFlight() {
        return ResponseEntity.ok(flightService.getBestFlight());
    }

}
