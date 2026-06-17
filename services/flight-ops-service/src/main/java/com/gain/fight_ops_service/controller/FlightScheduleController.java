package com.gain.fight_ops_service.controller;

import com.gain.fight_ops_service.service.FlightScheduleService;
import com.gain.payload.request.FlightScheduleRequest;
import com.gain.payload.response.ApiResponse;
import com.gain.payload.response.FlightScheduleResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/flight-schedules")
@RequiredArgsConstructor
public class FlightScheduleController {

    private final FlightScheduleService flightScheduleService;

    @PostMapping
    public ResponseEntity<FlightScheduleResponse> createFlightSchedule(
            @RequestHeader("X-Airline-Id") Long airlineId,
            @Valid @RequestBody FlightScheduleRequest request
    ) throws Exception {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        flightScheduleService.createFlightSchedule(
                                airlineId,
                                request
                        )
                );
    }

    @GetMapping("/{id}")
    public ResponseEntity<FlightScheduleResponse> getFlightScheduleById(
            @PathVariable Long id
    ) throws Exception {

        return ResponseEntity.ok(
                flightScheduleService.getFlightScheduleById(id)
        );
    }

    @GetMapping
    public ResponseEntity<List<FlightScheduleResponse>> getFlightSchedules(
            @RequestHeader("X-Airline-Id") Long airlineId
    ) {

        return ResponseEntity.ok(
                flightScheduleService.getFlightScheduleByAirline(airlineId)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<FlightScheduleResponse> updateFlightSchedule(
            @PathVariable Long id,
            @RequestBody FlightScheduleRequest request
    ) throws Exception {

        return ResponseEntity.ok(
                flightScheduleService.updateFlightSchedule(
                        id,
                        request
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteFlightSchedule(
            @PathVariable Long id
    ) throws Exception {

        flightScheduleService.deleteFlightSchedule(id);

        return ResponseEntity.ok(
                new ApiResponse("Schedule removed successfully")
        );
    }
}