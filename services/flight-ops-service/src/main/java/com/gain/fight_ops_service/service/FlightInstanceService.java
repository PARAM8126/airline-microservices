package com.gain.fight_ops_service.service;

import com.gain.payload.request.FlightInstanceRequest;
import com.gain.payload.response.FlightInstanceResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;

public interface FlightInstanceService {

    // Create Flight Instance
    FlightInstanceResponse createFlightInstance(
            Long airlineId,
            FlightInstanceRequest request
    );

    // Get Single Flight Instance
    FlightInstanceResponse getFlightInstanceById(
            Long id
    );

    // Get All Flight Instances By Airline
    Page<FlightInstanceResponse> getByAirlineId(
            Long airlineId,
            Long departureAirportId,
            Long arrivalAirportId,
            Long flightId,
            LocalDate onDate,
            Pageable pageable
    );

    // Update Flight Instance
    FlightInstanceResponse updateFlightInstance(
            Long id,
            FlightInstanceRequest request
    );

    // Delete Flight Instance
    void deleteFlightInstance(
            Long id
    );
}