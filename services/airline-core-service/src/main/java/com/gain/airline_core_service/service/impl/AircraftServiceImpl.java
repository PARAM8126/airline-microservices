package com.gain.airline_core_service.service.impl;

import com.gain.airline_core_service.mapper.AircraftMapper;
import com.gain.airline_core_service.model.Aircraft;
import com.gain.airline_core_service.model.Airline;
import com.gain.airline_core_service.repository.AircraftRepository;
import com.gain.airline_core_service.repository.AirlineRepository;
import com.gain.airline_core_service.service.AircraftService;
import com.gain.payload.request.AircraftRequest;
import com.gain.payload.response.AircraftResponse;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AircraftServiceImpl implements AircraftService {

    private final AircraftRepository aircraftRepository;
    private final AirlineRepository airlineRepository;

    @Override
    public AircraftResponse getAircraftById(Long id) {

        Aircraft aircraft =
                aircraftRepository.findById(id)
                        .orElseThrow(() ->
                                new EntityNotFoundException(
                                        "Aircraft not found with id: " + id));

        return AircraftMapper.toResponse(aircraft);
    }

    @Override
    public List<AircraftResponse> listAllAircraftsByOwner(Long ownerId) {

        Airline airline =
                airlineRepository.findByOwnerId(ownerId)
                        .orElseThrow(() ->
                                new EntityNotFoundException(
                                        "Airline not found"));

        return aircraftRepository.findByAirline(airline)
                .stream()
                .map(AircraftMapper::toResponse)
                .toList();
    }

    @Override
    public AircraftResponse createAircraft(
            AircraftRequest request,
            Long ownerId
    ) {

        Airline airline =
                airlineRepository.findByOwnerId(ownerId)
                        .orElseThrow(() ->
                                new EntityNotFoundException(
                                        "Airline not found"));

        if (aircraftRepository.existsByCode(
                request.getCode()
        )) {

            throw new IllegalArgumentException(
                    "Aircraft code already exists"
            );
        }

        Aircraft aircraft =
                AircraftMapper.toEntity(
                        request,
                        airline
                );

        return AircraftMapper.toResponse(
                aircraftRepository.save(
                        aircraft
                )
        );
    }

    @Override
    public AircraftResponse updateAircraft(
            Long id,
            AircraftRequest request,
            Long ownerId
    ) {

        Aircraft aircraft =
                aircraftRepository.findById(id)
                        .orElseThrow(() ->
                                new EntityNotFoundException(
                                        "Aircraft not found"));

        AircraftMapper.updateEntity(
                aircraft,
                request
        );

        return AircraftMapper.toResponse(
                aircraftRepository.save(
                        aircraft
                )
        );
    }

    @Override
    public void deleteAircraft(Long id) {

        Aircraft aircraft =
                aircraftRepository.findById(id)
                        .orElseThrow(() ->
                                new EntityNotFoundException(
                                        "Aircraft not found"));

        aircraftRepository.delete(aircraft);
    }
}