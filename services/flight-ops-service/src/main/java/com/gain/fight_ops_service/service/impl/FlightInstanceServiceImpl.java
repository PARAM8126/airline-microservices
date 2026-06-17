package com.gain.fight_ops_service.service.impl;

import com.gain.fight_ops_service.mapper.FlightInstanceMapper;
import com.gain.fight_ops_service.model.Flight;
import com.gain.fight_ops_service.model.FlightInstance;
import com.gain.fight_ops_service.repository.FlightInstanceRepository;
import com.gain.fight_ops_service.repository.FlightRepository;
import com.gain.fight_ops_service.service.FlightInstanceService;
import com.gain.payload.request.FlightInstanceRequest;
import com.gain.payload.response.AircraftResponse;
import com.gain.payload.response.AirlineResponse;
import com.gain.payload.response.AirportResponse;
import com.gain.payload.response.FlightInstanceResponse;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class FlightInstanceServiceImpl implements FlightInstanceService {

    private final FlightInstanceRepository flightInstanceRepository;
    private final FlightRepository flightRepository;

    @Override
    public FlightInstanceResponse createFlightInstance(
            Long airlineId,
            FlightInstanceRequest request) {

        Flight flight = flightRepository.findById(request.getFlightId())
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Flight not found with id : "
                                        + request.getFlightId()));

        // Dummy aircraft response
        AircraftResponse aircraft = AircraftResponse.builder()
                .id(1L)
                .totalSeats(90)
                .build();

        FlightInstance flightInstance =
                FlightInstanceMapper.toEntity(
                        request,
                        flight
                );

        flightInstance.setTotalSeats(
                aircraft.getTotalSeats()
        );

        flightInstance.setAvailableSeats(
                aircraft.getTotalSeats()
        );

        FlightInstance saved =
                flightInstanceRepository.save(
                        flightInstance
                );

        // TODO : create seat instances

        return convertToFlightInstanceResponse(saved);
    }

    @Override
    public FlightInstanceResponse getFlightInstanceById(
            Long id) {

        FlightInstance flightInstance =
                flightInstanceRepository.findById(id)
                        .orElseThrow(() ->
                                new EntityNotFoundException(
                                        "Flight instance not found with id "
                                                + id));

        return convertToFlightInstanceResponse(
                flightInstance
        );
    }

    @Override
    public Page<FlightInstanceResponse> getByAirlineId(
            Long airlineId,
            Long departureAirportId,
            Long arrivalAirportId,
            Long flightId,
            LocalDate onDate,
            Pageable pageable) {

        LocalDateTime start =
                onDate != null
                        ? onDate.atStartOfDay()
                        : null;

        LocalDateTime end =
                onDate != null
                        ? onDate.plusDays(1)
                        .atStartOfDay()
                        : null;

        return flightInstanceRepository.findByAirlineId(
                        airlineId,
                        departureAirportId,
                        arrivalAirportId,
                        flightId,
                        start,
                        end,
                        pageable
                )
                .map(this::convertToFlightInstanceResponse);
    }

    @Override
    public FlightInstanceResponse updateFlightInstance(
            Long id,
            FlightInstanceRequest request) {

        FlightInstance existing =
                flightInstanceRepository.findById(id)
                        .orElseThrow(() ->
                                new EntityNotFoundException(
                                        "Flight instance not found"));

        FlightInstanceMapper.updateEntity(
                request,
                existing
        );

        FlightInstance updated =
                flightInstanceRepository.save(
                        existing
                );

        return convertToFlightInstanceResponse(
                updated
        );
    }

    @Override
    public void deleteFlightInstance(Long id) {

        FlightInstance existing =
                flightInstanceRepository.findById(id)
                        .orElseThrow(() ->
                                new EntityNotFoundException(
                                        "Flight instance not found"));

        flightInstanceRepository.delete(existing);
    }

    /**
     * Common Response Builder
     */
    private FlightInstanceResponse convertToFlightInstanceResponse(
            FlightInstance flightInstance) {

        AirlineResponse airline =
                AirlineResponse.builder()
                        .id(flightInstance.getAirlineId())
                        .build();

        AirportResponse departureAirport =
                AirportResponse.builder()
                        .id(flightInstance.getDepartureAirportId())
                        .build();

        AirportResponse arrivalAirport =
                AirportResponse.builder()
                        .id(flightInstance.getArrivalAirportId())
                        .build();

        AircraftResponse aircraftResponse =
                AircraftResponse.builder()
                        .id(
                                flightInstance.getFlight()
                                        .getAircraftId()
                        )
                        .build();

        return FlightInstanceMapper.toResponse(
                flightInstance,
                aircraftResponse,
                airline,
                departureAirport,
                arrivalAirport
        );
    }
}