package com.gain.location_service.Repository;

import com.gain.location_service.model.Airport;

import com.gain.payload.response.AirportResponse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface AirportRepository extends JpaRepository<Airport, Long> {

   Optional<Airport> findByIataCode(String iataCode);

   List<Airport> findByCityId(Long cityId);

//   Collection<Object> findByCityId(Long cityId);
}

