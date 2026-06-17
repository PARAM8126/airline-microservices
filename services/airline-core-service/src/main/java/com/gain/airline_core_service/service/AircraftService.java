package com.gain.airline_core_service.service;

import com.gain.payload.request.AircraftRequest;
import com.gain.payload.response.AircraftResponse;

import java.util.List;

public interface AircraftService {



    AircraftResponse getAircraftById(Long id);

    List<AircraftResponse> listAllAircraftsByOwner(Long ownerId);

    AircraftResponse createAircraft(
            AircraftRequest request,
            Long ownerId
    );

    AircraftResponse updateAircraft(
            Long id,
            AircraftRequest request,
            Long ownerId
    );

    void deleteAircraft(Long id);


}
