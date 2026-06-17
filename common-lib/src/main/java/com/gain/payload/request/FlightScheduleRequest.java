package com.gain.payload.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FlightScheduleRequest {

    @NotNull(message = "Flight ID is required")
    private Long flightId;

    @NotNull(message = "Departure Airport ID is required")
    private Long departureAirportId;

    @NotNull(message = "Arrival Airport ID is required")
    private Long arrivalAirportId;

    @NotNull(message = "Departure time is required")
    private LocalTime departureTime;

    @NotNull(message = "Arrival time is required")
    private LocalTime arrivalTime;

    @NotNull(message = "Start date is required")
    private LocalDate startDate;

    private LocalDate endDate;


    @NotEmpty(message = "Operating days are required")
    private List<DayOfWeek> operatingDays;


    private Boolean isActive;
}