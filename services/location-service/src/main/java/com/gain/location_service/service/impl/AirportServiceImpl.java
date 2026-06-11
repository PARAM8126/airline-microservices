package com.gain.location_service.service.impl;

import com.gain.location_service.Repository.AirportRepository;
import com.gain.location_service.Repository.CityRepository;
import com.gain.location_service.mapper.AirportMapper;
import com.gain.location_service.model.Airport;
import com.gain.location_service.model.City;
import com.gain.location_service.service.AirportService;
import com.gain.payload.request.AirportRequest;
import com.gain.payload.response.AirportResponse;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class AirportServiceImpl implements AirportService {


    private final AirportRepository airportRepository;
    private final CityRepository cityRepository;



    @Override
    @Transactional
    public AirportResponse createAirport(AirportRequest request) {
        if (airportRepository.findByIataCode(request.getIataCode()).isPresent()) {
            throw new EntityNotFoundException("Airport with IATA code already exists.");
        }

        City city = cityRepository.findById(request.getCityId())
                .orElseThrow(() -> new EntityNotFoundException("City not found with id: " + request.getCityId()));

        Airport airport = AirportMapper.toEntity(request);
        airport.setCity(city);

        Airport savedAirport = airportRepository.save(airport);
        return AirportMapper.toResponse(savedAirport);
    }

    @Override
    public List<AirportResponse> createBulkAirports(List<AirportRequest> requests) {
        return null;
    }

    @Override
    public AirportResponse getAirportById(Long id) {
        Airport airport = airportRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Airport not found with id: " + id));
        return AirportMapper.toResponse(airport);
    }

    @Override
    public List<AirportResponse> getAllAirports() {
        return airportRepository.findAll().stream()
                .map(AirportMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public AirportResponse updateAirport(Long id, AirportRequest request) {

        Airport existingAirport = airportRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Airport not found with id: " + id));

        if (request.getIataCode() != null
                && !existingAirport.getIataCode().equals(request.getIataCode())
                && airportRepository.findByIataCode(request.getIataCode()).isPresent()) {
            throw new EntityNotFoundException("Airport with IATA code already exists.");
        }

        AirportMapper.updateEntity(request, existingAirport);

        return AirportMapper.toResponse(airportRepository.save(existingAirport));

    }

    @Override
    public void deleteAirport(Long id) {
        Airport airport = airportRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Airport not found with id: " + id));
        airportRepository.delete(airport);

    }

    @Override
    public List<AirportResponse> getAirportsByCityId(Long cityId) {
        return airportRepository.findByCityId(cityId).stream()
                .map(AirportMapper::toResponse)
                .collect(Collectors.toList());
    }
}
