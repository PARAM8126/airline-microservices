package com.gain.fight_ops_service.service.impl;

import com.gain.enums.FlightStatus;
import com.gain.fight_ops_service.mapper.FlightScheduleMapper;
import com.gain.fight_ops_service.model.Flight;
import com.gain.fight_ops_service.model.FlightSchedule;
import com.gain.fight_ops_service.repository.FlightRepository;
import com.gain.fight_ops_service.repository.FlightScheduleRepository;
import com.gain.fight_ops_service.service.FlightInstanceService;
import com.gain.fight_ops_service.service.FlightScheduleService;
import com.gain.payload.request.FlightInstanceRequest;
import com.gain.payload.request.FlightScheduleRequest;
import com.gain.payload.response.AirportResponse;
import com.gain.payload.response.FlightScheduleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FlightScheduleServiceImpl implements FlightScheduleService {

    private final FlightRepository flightRepository;
    private final FlightScheduleRepository flightScheduleRepository;
    private final FlightInstanceService flightInstanceService;

    @Override
    public FlightScheduleResponse createFlightSchedule(
            Long airlineId,
            FlightScheduleRequest request) throws Exception {

        Flight flight = flightRepository.findById(request.getFlightId())
                .orElseThrow(() ->
                        new Exception("Flight not found with given id"));

        if (request.getEndDate().isBefore(request.getStartDate())) {
            throw new Exception("End date is before start date");
        }

        FlightSchedule flightSchedule =
                FlightScheduleMapper.toEntity(request, flight);

        FlightSchedule savedSchedule =
                flightScheduleRepository.save(flightSchedule);

        createFlightInstances(airlineId, savedSchedule, flight);

        return convertToFlightScheduleResponse(savedSchedule);
    }

    private void createFlightInstances(
            Long airlineId,
            FlightSchedule savedSchedule,
            Flight flight) throws Exception {

        List<DayOfWeek> operatingDays =
                savedSchedule.getOperatingDays();

        LocalDate startDate = savedSchedule.getStartDate();
        LocalDate endDate = savedSchedule.getEndDate();

        for (LocalDate date = startDate;
             !date.isAfter(endDate);
             date = date.plusDays(1)) {

            if (operatingDays.contains(date.getDayOfWeek())) {

                FlightInstanceRequest request =
                        FlightInstanceRequest.builder()
                                .scheduleId(savedSchedule.getId())
                                .flightId(flight.getId())
                                .arrivalAirportId(flight.getArrivalAirportId())
                                .departureAirportId(flight.getDepartureAirportId())
                                .status(FlightStatus.SCHEDULED)
                                .build();

                request.setDepartureDateTime(
                        LocalDateTime.of(
                                date,
                                savedSchedule.getDepartureTime()
                        )
                );

                request.setArrivalDateTime(
                        LocalDateTime.of(
                                date,
                                savedSchedule.getArrivalTime()
                        )
                );

                flightInstanceService.createFlightInstance(
                        airlineId,
                        request
                );
            }
        }
    }

    @Override
    public FlightScheduleResponse getFlightScheduleById(Long id)
            throws Exception {

        FlightSchedule flightSchedule =
                flightScheduleRepository.findById(id)
                        .orElseThrow(() ->
                                new Exception("Flight Schedule not found"));

        return convertToFlightScheduleResponse(flightSchedule);
    }

    @Override
    public List<FlightScheduleResponse> getFlightScheduleByAirline(
            Long airlineId) {

        List<FlightSchedule> schedules =
                flightScheduleRepository.findByFlightAirlineId(airlineId);

        return schedules.stream()
                .map(this::convertToFlightScheduleResponse)
                .toList();
    }

    @Override
    public FlightScheduleResponse updateFlightSchedule(
            Long id,
            FlightScheduleRequest request) throws Exception {

        FlightSchedule flightSchedule =
                flightScheduleRepository.findById(id)
                        .orElseThrow(() ->
                                new Exception("Flight Schedule not found"));

        FlightScheduleMapper.updateEntity(
                request,
                flightSchedule
        );

        FlightSchedule updatedSchedule =
                flightScheduleRepository.save(flightSchedule);

        return convertToFlightScheduleResponse(updatedSchedule);
    }

    @Override
    public void deleteFlightSchedule(Long id) throws Exception {

        FlightSchedule flightSchedule =
                flightScheduleRepository.findById(id)
                        .orElseThrow(() ->
                                new Exception("Flight Schedule not found"));

        flightScheduleRepository.delete(flightSchedule);
    }

    private FlightScheduleResponse convertToFlightScheduleResponse(
            FlightSchedule flightSchedule) {

        AirportResponse departureAirport =
                AirportResponse.builder()
                        .id(flightSchedule.getDepartureAirportId())
                        .build();

        AirportResponse arrivalAirport =
                AirportResponse.builder()
                        .id(flightSchedule.getArrivalAirportId())
                        .build();

        return FlightScheduleMapper.toResponse(
                flightSchedule,
                arrivalAirport,
                departureAirport
        );
    }

}
