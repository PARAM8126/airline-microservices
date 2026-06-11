package com.gain.location_service.service.impl;
import com.gain.location_service.Repository.CityRepository;
import com.gain.location_service.mapper.CityMapper;
import com.gain.location_service.model.City;
import com.gain.location_service.service.CityService;
import com.gain.payload.request.CityRequest;
import com.gain.payload.response.CityResponse;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CityServiceImpl implements CityService {

    private final CityRepository cityRepository;

    @Override
    public CityResponse createCity(CityRequest request) {

        if (cityRepository.existsByCityCode(request.getCityCode())) {
            throw new EntityNotFoundException("City with given code already exists");
        }

        City city = CityMapper.toEntity(request);

        City savedCity = cityRepository.save(city);

        return CityMapper.toResponse(savedCity);
    }

    @Override
    public CityResponse getCityById(Long id) {

        City city = cityRepository.findById(id)
                .orElseThrow(
                        () -> new EntityNotFoundException("City not found with id: " + id)
                );

        return CityMapper.toResponse(city);
    }

    @Override
    public CityResponse updateCity(Long id, CityRequest request) {

        City city = cityRepository.findById(id)
                .orElseThrow(
                        () -> new EntityNotFoundException("City not found with id: " + id)
                );

        if (cityRepository.existsByCityCodeAndIdNot(
                request.getCityCode(),
                id
        )) {
            throw new EntityNotFoundException("City with given code already exists");
        }

        CityMapper.updateEntity(city, request);

        City updatedCity = cityRepository.save(city);

        return CityMapper.toResponse(updatedCity);
    }

    @Override
    public void deleteCity(Long id) {

        City city = cityRepository.findById(id)
                .orElseThrow(
                        () -> new EntityNotFoundException("City not found with id: " + id)
                );

        cityRepository.delete(city);
    }

    @Override
    public Page<CityResponse> getAllCities(Pageable pageable) {

        return cityRepository
                .findAll(pageable)
                .map(CityMapper::toResponse);
    }

    @Override
    public Page<CityResponse> searchCities(
            String keyword,
            Pageable pageable
    ) {

        return cityRepository
                .searchByKeyword(keyword, pageable)
                .map(CityMapper::toResponse);
    }

    @Override
    public Page<CityResponse> getCitiesByCountryCode(
            String countryCode,
            Pageable pageable
    ) {

        return cityRepository
                .findByCountryCodeIgnoreCase(
                        countryCode,
                        pageable
                )
                .map(CityMapper::toResponse);
    }

    @Override
    public boolean cityExists(String cityCode) {

        return cityRepository.existsByCityCode(cityCode);
    }

}

