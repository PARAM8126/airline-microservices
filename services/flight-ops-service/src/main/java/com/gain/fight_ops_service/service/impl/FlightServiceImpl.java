package com.gain.fight_ops_service.service.impl;

import com.gain.enums.FlightStatus;
import com.gain.fight_ops_service.mapper.FlightMapper;
import com.gain.fight_ops_service.model.Flight;
import com.gain.fight_ops_service.repository.FlightRepository;
import com.gain.fight_ops_service.service.FlightService;
import com.gain.payload.request.FlightRequest;
import com.gain.payload.response.AircraftResponse;
import com.gain.payload.response.AirlineResponse;
import com.gain.payload.response.AirportResponse;
import com.gain.payload.response.FlightResponse;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FlightServiceImpl implements FlightService {


    private final FlightRepository flightRepository;

    @Override
    public FlightResponse createFlight(
            Long airlineId,
            FlightRequest flightRequest) {

        if (flightRepository.existsByFlightNumber(
                flightRequest.getFlightNumber())) {

            throw new RuntimeException(
                    "Flight already exists with number : "
                            + flightRequest.getFlightNumber());
        }

        Flight flight = FlightMapper.toEntity(flightRequest);

        // airlineId request se nahi, authenticated user context se
        flight.setAirlineId(airlineId);

        Flight savedFlight = flightRepository.save(flight);

        return convertToFlightResponse(savedFlight);
    }

    @Override
    public Page<FlightResponse> getFlightsByAirline(
            Long airlineId,
            Long departureAirportId,
            Long arrivalAirportId,
            Pageable pageable) {

        return flightRepository.findByAirlineId(
                        airlineId,
                        departureAirportId,
                        arrivalAirportId,
                        pageable
                ).map(this::convertToFlightResponse);
    }

    @Override
    public FlightResponse getFlightById(Long id) {

        Flight flight = flightRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Flight not found with id : " + id));

        return convertToFlightResponse(flight);
    }

    @Override
    public FlightResponse updateFlight(
            Long id,
            FlightRequest flightRequest) {

        Flight existingFlight =
                flightRepository.findById(id)
                        .orElseThrow(() ->
                                new EntityNotFoundException(
                                        "Flight not found with id : " + id));

        if (flightRequest.getFlightNumber() != null
                && flightRepository.existsByFlightNumberAndIdNot(
                flightRequest.getFlightNumber(),
                id)) {

            throw new RuntimeException(
                    "Flight Number already exists");
        }

        FlightMapper.updateEntity(
                flightRequest,
                existingFlight
        );

        Flight updatedFlight = flightRepository.save(existingFlight);

        return convertToFlightResponse(updatedFlight);
    }

    @Override
    public FlightResponse changeStatus(
            Long id,
            FlightStatus status) {

        Flight flight = flightRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Flight not found with id : " + id));

        flight.setStatus(status);

        Flight updatedFlight = flightRepository.save(flight);

        return convertToFlightResponse(updatedFlight);
    }


    @Override
    public void deleteFlight(
            Long airlineId,
            Long id) {

        Flight flight = flightRepository.findByAirlineIdAndId(airlineId, id)
                .orElseThrow(() -> new EntityNotFoundException("Flight not found with id : " + id + " for airline : " + airlineId));
        flightRepository.delete(flight);
    }

    /**
     * Common Response Builder
     * Future me Feign Clients yahan use honge.
     */
    private FlightResponse convertToFlightResponse(
            Flight flight) {

        AircraftResponse aircraftResponse =
                AircraftResponse.builder()
                        .id(flight.getAircraftId())
                        .build();

        AirlineResponse airlineResponse =
                AirlineResponse.builder()
                        .id(flight.getAirlineId())
                        .build();

        AirportResponse departureAirport =
                AirportResponse.builder()
                        .id(flight.getDepartureAirportId())
                        .build();

        AirportResponse arrivalAirport =
                AirportResponse.builder()
                        .id(flight.getArrivalAirportId())
                        .build();

        return FlightMapper.toResponse(
                flight,
                airlineResponse,
                aircraftResponse,
                departureAirport,
                arrivalAirport
        );
    }


}
