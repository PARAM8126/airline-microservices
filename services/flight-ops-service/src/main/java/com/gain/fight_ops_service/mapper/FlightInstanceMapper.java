package com.gain.fight_ops_service.mapper;

import com.gain.enums.FlightStatus;
import com.gain.fight_ops_service.model.Flight;
import com.gain.fight_ops_service.model.FlightInstance;
import com.gain.payload.request.FlightInstanceRequest;
import com.gain.payload.response.AircraftResponse;
import com.gain.payload.response.AirlineResponse;
import com.gain.payload.response.AirportResponse;
import com.gain.payload.response.FlightInstanceResponse;

public class FlightInstanceMapper {

    /**
     * Request -> Entity
     */
    public static FlightInstance toEntity(
            FlightInstanceRequest request,
            Flight flight
    ) {

        if (request == null || flight == null) {
            return null;
        }

        return FlightInstance.builder()
                .flight(flight)
                .airlineId(flight.getAirlineId())

                .scheduleId(request.getScheduleId())

                .departureAirportId(
                        request.getDepartureAirportId()
                )

                .arrivalAirportId(
                        request.getArrivalAirportId()
                )

                .departureDateTime(
                        request.getDepartureDateTime()
                )

                .arrivalDateTime(
                        request.getArrivalDateTime()
                )

                .totalSeats(
                        request.getTotalSeats()
                )

                .availableSeats(
                        request.getAvailableSeats()
                )

                .status(
                        request.getStatus() != null
                                ? request.getStatus()
                                : FlightStatus.SCHEDULED
                )

                .minAdvanceBookingDays(
                        request.getMinAdvanceBookingDays()
                )

                .minAdvanceBookingDays(
                        request.getMaxAdvanceBookingDays()
                )

                .isActive(
                        request.getIsActive() != null
                                ? request.getIsActive()
                                : true
                )

                .build();
    }

    /**
     * Entity -> Response
     */
    public static FlightInstanceResponse toResponse(
            FlightInstance fi,
            AircraftResponse aircraftResponse,
            AirlineResponse airline,
            AirportResponse departureAirport,
            AirportResponse arrivalAirport
    ) {

        if (fi == null) {
            return null;
        }

        return FlightInstanceResponse.builder()

                .id(fi.getId())

                .flightId(
                        fi.getFlight() != null
                                ? fi.getFlight().getId()
                                : null
                )

                .flightNumber(
                        fi.getFlight() != null
                                ? fi.getFlight().getFlightNumber()
                                : null
                )

                .airlineId(fi.getAirlineId())

                .airlineName(
                        airline != null
                                ? airline.getName()
                                : null
                )

                .airlineLogo(
                        airline != null
                                ? airline.getLogoUrl()
                                : null
                )

                .aircraftId(
                        fi.getFlight() != null
                                ? fi.getFlight().getAircraftId()
                                : null
                )

                .aircraftModel(
                        aircraftResponse != null
                                ? aircraftResponse.getModel()
                                : null
                )

                .aircraftCode(
                        aircraftResponse != null
                                ? aircraftResponse.getCode()
                                : null
                )

                .departureAirport(departureAirport)

                .arrivalAirport(arrivalAirport)

                .departureDateTime(
                        fi.getDepartureDateTime()
                )

                .arrivalDateTime(
                        fi.getArrivalDateTime()
                )

                .formattedDuration(
                        fi.getFormattedDuration()
                )

                .totalSeats(
                        fi.getTotalSeats()
                )

                .availableSeats(
                        fi.getAvailableSeats()
                )

                .status(
                        fi.getStatus()
                )

                .minAdvanceBookingDays(
                        fi.getMinAdvanceBookingDays()
                )

                .maxAdvanceBookingDays(
                        fi.getMaxAdvanceBookingDays()
                )

                .isActive(
                        fi.getIsActive()
                )

                .build();
    }

    /**
     * Update Existing Entity
     */
    public static void updateEntity(
            FlightInstanceRequest request,
            FlightInstance existing
    ) {

        if (request == null || existing == null) {
            return;
        }

        if (request.getDepartureAirportId() != null) {
            existing.setDepartureAirportId(
                    request.getDepartureAirportId()
            );
        }

        if (request.getArrivalAirportId() != null) {
            existing.setArrivalAirportId(
                    request.getArrivalAirportId()
            );
        }

        if (request.getDepartureDateTime() != null) {
            existing.setDepartureDateTime(
                    request.getDepartureDateTime()
            );
        }

        if (request.getArrivalDateTime() != null) {
            existing.setArrivalDateTime(
                    request.getArrivalDateTime()
            );
        }

        if (request.getTotalSeats() != null) {
            existing.setTotalSeats(
                    request.getTotalSeats()
            );
        }

        if (request.getAvailableSeats() != null) {
            existing.setAvailableSeats(
                    request.getAvailableSeats()
            );
        }

        if (request.getStatus() != null) {
            existing.setStatus(
                    request.getStatus()
            );
        }

        if (request.getMinAdvanceBookingDays() != null) {
            existing.setMinAdvanceBookingDays(
                    request.getMinAdvanceBookingDays()
            );
        }

        if (request.getMaxAdvanceBookingDays() != null) {
            existing.setMaxAdvanceBookingDays(
                    request.getMaxAdvanceBookingDays()
            );
        }

        if (request.getIsActive() != null) {
            existing.setIsActive(
                    request.getIsActive()
            );
        }
    }
}