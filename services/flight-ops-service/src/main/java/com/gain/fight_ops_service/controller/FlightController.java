package com.gain.fight_ops_service.controller;

import com.gain.enums.FlightStatus;
import com.gain.fight_ops_service.service.FlightService;
import com.gain.payload.request.FlightRequest;
import com.gain.payload.response.FlightResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/flights")
@RequiredArgsConstructor
public class FlightController {

    private final FlightService flightService;

    // ==========================
    // CREATE FLIGHT
    // ==========================
    @PostMapping
    public ResponseEntity<FlightResponse> createFlight(
            @RequestHeader("X-Airline-Id") Long airlineId,
            @Valid @RequestBody FlightRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        flightService.createFlight(
                                airlineId,
                                request
                        )
                );
    }

    // ==========================
    // GET ALL FLIGHTS
    // ==========================
    @GetMapping
    public ResponseEntity<Page<FlightResponse>> getFlights(

            @RequestParam Long airlineId,

            @RequestParam(required = false)
            Long departureAirportId,

            @RequestParam(required = false)
            Long arrivalAirportId,

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
            int size) {

        Pageable pageable =
                PageRequest.of(page, size);

        return ResponseEntity.ok(
                flightService.getFlightsByAirline(
                        airlineId,
                        departureAirportId,
                        arrivalAirportId,
                        pageable
                )
        );
    }

    // ==========================
    // GET FLIGHT BY ID
    // ==========================
    @GetMapping("/{id}")
    public ResponseEntity<FlightResponse> getFlightById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                flightService.getFlightById(id)
        );
    }

    // ==========================
    // UPDATE FLIGHT
    // ==========================
    @PutMapping("/{id}")
    public ResponseEntity<FlightResponse> updateFlight(
            @PathVariable Long id,
            @Valid @RequestBody FlightRequest request) {

        return ResponseEntity.ok(
                flightService.updateFlight(
                        id,
                        request
                )
        );
    }

    // ==========================
    // CHANGE STATUS
    // ==========================
    @PatchMapping("/{id}/status")
    public ResponseEntity<FlightResponse> changeStatus(
            @PathVariable Long id,
            @RequestBody FlightStatus status) {

        return ResponseEntity.ok(
                flightService.changeStatus(
                        id,
                        status
                )
        );
    }

    // ==========================
    // DELETE FLIGHT
    // ==========================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFlight(

            @PathVariable Long id,

            @RequestHeader("X-Airline-Id")
            Long airlineId) {

        flightService.deleteFlight(
                airlineId,
                id
        );

        return ResponseEntity.noContent().build();
    }

    // ==========================
    // BUSINESS OPERATIONS
    // ==========================
/*
    @PostMapping("/{id}/boarding")
    public ResponseEntity<FlightResponse> boardingFlight(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                flightService.changeStatus(
                        id,
                        FlightStatus.BOARDING
                )
        );
    }

    @PostMapping("/{id}/depart")
    public ResponseEntity<FlightResponse> departFlight(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                flightService.changeStatus(
                        id,
                        FlightStatus.DEPARTED
                )
        );
    }

    @PostMapping("/{id}/land")
    public ResponseEntity<FlightResponse> landFlight(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                flightService.changeStatus(
                        id,
                        FlightStatus.LANDED
                )
        );
    }

    @PostMapping("/{id}/delay")
    public ResponseEntity<FlightResponse> delayFlight(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                flightService.changeStatus(
                        id,
                        FlightStatus.DELAYED
                )
        );
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<FlightResponse> cancelFlight(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                flightService.changeStatus(
                        id,
                        FlightStatus.CANCELLED
                )
        ); */
    }
/*
POST    /api/flights
GET     /api/flights
GET     /api/flights/{id}
PUT     /api/flights/{id}
PATCH   /api/flights/{id}/status
DELETE  /api/flights/{id}

POST    /api/flights/{id}/boarding
POST    /api/flights/{id}/depart
POST    /api/flights/{id}/land
POST    /api/flights/{id}/delay
POST    /api/flights/{id}/cancel
 */