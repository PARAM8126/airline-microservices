package com.gain.payload.request;


import com.gain.enums.FlightStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FlightRequest {


    @NotBlank(message = "Flight Number is required")
    private String flightNumber;


    private Long airlineId;

    @NotNull(message = "Aircraft Id is required")
    private Long aircraftId;

    @NotNull(message = "Departure Airport Id is required")
    private Long departureAirportId;

    @NotNull(message = "Arrival Airport Id is required")
    private Long arrivalAirportId;

    @NotNull(message = "Flight Status is required")
    private FlightStatus flightStatus;



}
