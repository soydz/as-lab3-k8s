package com.soydz.service;

import com.soydz.dao.IFlightDAO;
import com.soydz.exception.DataNotFoundException;
import com.soydz.model.Flight;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FlightServiceImpl implements IFlightService {

    private final IFlightDAO IFlightDAO;

    public FlightServiceImpl(IFlightDAO IFlightDAO) {
        this.IFlightDAO = IFlightDAO;
    }

    @Override
    public Flight save(Flight flight) {
        return IFlightDAO.save(flight);
    }

    @Override
    public void deleteById(Long idFlight) {
        IFlightDAO.deleteById(idFlight);
    }

    @Override
    public Iterable<Flight> getAll() {
        return IFlightDAO.findAll();
    }

    @Override
    public Optional<Flight> getById(Long idFlight) {
        return IFlightDAO.findById(idFlight);
    }

    @Override
    public Flight update(Flight flight) {
        Flight oldFlight = IFlightDAO.findById(flight.getId()).orElseThrow(() -> new DataNotFoundException("Vuelo no encontrado"));

        oldFlight.setAircraftName(flight.getAircraftName());
        oldFlight.setFlightNumber(flight.getFlightNumber());
        oldFlight.setOrigin(flight.getOrigin());
        oldFlight.setDestination(flight.getDestination());
        oldFlight.setCapacity(flight.getCapacity());
        oldFlight.setPassengerRating(flight.getPassengerRating());
        oldFlight.setFlightPlan(flight.getFlightPlan());
        oldFlight.setCompleted(flight.isCompleted());

        return save(flight);
    }

    @Override
    public List<Flight> getBestFlight() {
        return IFlightDAO.getBestFlights();
    }

    @Override
    public boolean existsById(Long id) {
        return IFlightDAO.existsById(id);
    }
}
