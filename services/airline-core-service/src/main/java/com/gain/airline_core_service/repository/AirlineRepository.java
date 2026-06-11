package com.gain.airline_core_service.repository;

import com.gain.airline_core_service.model.Airline;
import com.gain.enums.AirlineStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AirlineRepository extends JpaRepository<Airline, Long> {

    Optional<Airline> findByOwnerId(Long ownerId);

    java.util.List<Airline> findByStatus(AirlineStatus status);
}
