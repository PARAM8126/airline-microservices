package com.gain.fight_ops_service.mapper;

import com.gain.enums.FlightStatus;
import com.gain.fight_ops_service.model.Flight;
import com.gain.payload.request.FlightRequest;
import com.gain.payload.response.AircraftResponse;
import com.gain.payload.response.AirlineResponse;
import com.gain.payload.response.AirportResponse;
import com.gain.payload.response.FlightResponse;

public class FlightMapper {


    // Request -> Entity
    public static Flight toEntity(FlightRequest request) {

        if (request == null) {
            return null;
        }

        return Flight.builder()
                .flightNumber(request.getFlightNumber())
                .airlineId(request.getAirlineId())
                .aircraftId(request.getAircraftId())
                .departureAirportId(request.getDepartureAirportId())
                .arrivalAirportId(request.getArrivalAirportId())
                .status(request.getFlightStatus())
                .build();
    }





    public static FlightResponse toResponse(
            Flight flight,
            AirlineResponse airlineResponse,
            AircraftResponse aircraftResponse,
            AirportResponse departureAirport,
            AirportResponse arrivalAirport
    ) {

        if (flight == null) {
            return null;
        }

        return FlightResponse.builder()
                .id(flight.getId())
                .flightNumber(flight.getFlightNumber())
                .airline(airlineResponse)
                .aircraft(aircraftResponse)
                .departureAirport(departureAirport)
                .arrivalAirport(arrivalAirport)
                .status(flight.getStatus())
                .createdAt(flight.getCreatedAt())
                .updatedAt(flight.getUpdatedAt())
                .build();
    }

    public static void updateEntity(
            FlightRequest request,
            Flight existing
    ) {
        if (request == null || existing == null) {
            return;
        }
        if (request.getFlightNumber() != null) {
            existing.setFlightNumber(request.getFlightNumber());
        }
        if (request.getAirlineId() != null) {
            existing.setAirlineId(request.getAirlineId());
        }
        if (request.getAircraftId() != null) {
            existing.setAircraftId(request.getAircraftId());
        }
        if (request.getDepartureAirportId() != null) {
            existing.setDepartureAirportId(
                    request.getDepartureAirportId());
        }

        if (request.getArrivalAirportId() != null) {
            existing.setArrivalAirportId(
                    request.getArrivalAirportId());
        }
        if (request.getFlightStatus() != null) {
            existing.setStatus(
                    request.getFlightStatus());
        }
        }
    }
