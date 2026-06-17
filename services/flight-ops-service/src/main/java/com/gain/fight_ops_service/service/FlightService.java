package com.gain.fight_ops_service.service;
import com.gain.enums.FlightStatus;
import com.gain.payload.request.FlightRequest;
import com.gain.payload.response.FlightResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface FlightService {

    // Create Flight
    FlightResponse createFlight(Long airlineId, FlightRequest flightRequest);

    Page<FlightResponse> getFlightsByAirline(Long airlineId,
                                           Long departureAirportId,
                                           Long arrivalAirportId,
                                             Pageable pageable);

    // Get Single Flight
    FlightResponse getFlightById(Long id);

    // Update Flight
    FlightResponse updateFlight(Long id, FlightRequest flightRequest);

    // Change Flight Status
    FlightResponse changeStatus(Long id, FlightStatus status);

    // Delete Flight
    void deleteFlight(Long airlineId, Long id);

}
