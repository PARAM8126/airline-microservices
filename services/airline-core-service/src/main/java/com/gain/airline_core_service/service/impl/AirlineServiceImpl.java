package com.gain.airline_core_service.service.impl;

import com.gain.airline_core_service.mapper.AirlineMapper;
import com.gain.airline_core_service.model.Airline;
import com.gain.airline_core_service.repository.AirlineRepository;
import com.gain.airline_core_service.service.AirlineService;
import com.gain.enums.AirlineStatus;
import com.gain.payload.request.AirlineRequest;
import com.gain.payload.response.AirlineDropdownItem;
import com.gain.payload.response.AirlineResponse;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class  AirlineServiceImpl implements AirlineService {

    private final AirlineRepository airlineRepository;

    // ---------- CRUD ----------

    @Override
    public AirlineResponse createAirline(AirlineRequest request, Long ownerId) {
        Airline airline = AirlineMapper.toEntity(request, ownerId);
        Airline saved = airlineRepository.save(airline);
        return AirlineMapper.toResponse(saved);
    }

    @Override
    public AirlineResponse getAirlineByOwner(Long ownerId) {
        Airline airline = airlineRepository.findByOwnerId(ownerId)
                .orElseThrow(() -> new EntityNotFoundException("Airline not found for owner: " + ownerId));
        return AirlineMapper.toResponse(airline);
    }

    @Override
    public AirlineResponse getAirlineById(Long id) {
        Airline airline = airlineRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Airline not found"));
        return AirlineMapper.toResponse(airline);
    }

    @Override
    public Page<AirlineResponse> getAllAirlines(Pageable pageable) {
        return airlineRepository
                .findAll(pageable).map(AirlineMapper::toResponse);
    }

    @Override
    public AirlineResponse updateAirline(AirlineRequest request, Long ownerId) {
        Airline airline = airlineRepository.findByOwnerId(ownerId)
                .orElseThrow(() -> new EntityNotFoundException("Airline not found for owner: " + ownerId));

        AirlineMapper.updateEntity(airline, request);
        return AirlineMapper.toResponse(airlineRepository.save(airline));
    }

    @Override
    public void deleteAirline(Long id, Long ownerId) {
        Airline airline = airlineRepository.findByOwnerId(ownerId)
                .orElseThrow(() -> new EntityNotFoundException("Airline not found for owner: " + ownerId));
        airlineRepository.delete(airline);
    }

    // ---------- Business Operations ----------



    @Override

public AirlineResponse changeStatusByAdmin(Long airlineId, AirlineStatus status) {
    Airline airline = airlineRepository.findById(airlineId)
            .orElseThrow(() -> new EntityNotFoundException("Airline not found with ID: " + airlineId));
    airline.setStatus(status);
    return AirlineMapper.toResponse(airlineRepository.save(airline));
}


// ---------- Search / Filters ----------

@Override
public List<AirlineDropdownItem> getAirlinesForDropdown() {
    return airlineRepository.findByStatus(AirlineStatus.ACTIVE).stream()
            .map(a -> AirlineDropdownItem.builder()
                    .id(a.getId())
                    .name(a.getName())
                    .iataCode(a.getIataCode())
                    .icaoCode(a.getIcaoCode())
                    .logoUrl(a.getLogoUrl())
                    .country(a.getCountry())
                    .build())
            .toList();
}



}
