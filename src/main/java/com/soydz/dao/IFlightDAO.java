package com.soydz.dao;

import com.soydz.model.Flight;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IFlightDAO extends CrudRepository<Flight, Long> {

    @Query("SELECT f from Flight f where f.passengerRating >= 4 AND f.completed = true")
    public List<Flight> getBestFlights();
}
