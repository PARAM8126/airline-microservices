package com.gain.location_service.controller;

import com.gain.location_service.service.CityService;
import com.gain.payload.request.CityRequest;
import com.gain.payload.response.ApiResponse;
import com.gain.payload.response.CityResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/cities")
public class CityController {

    private final CityService cityService;

    // ================= CREATE =================

    @PostMapping
    public ResponseEntity<CityResponse> createCity(
            @Valid @RequestBody CityRequest request)
            throws Exception {

        CityResponse response = cityService.createCity(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // ================= GET BY ID =================

    @GetMapping("/{id}")
    public ResponseEntity<CityResponse> getCityById(
            @PathVariable Long id)
            throws Exception {

        return ResponseEntity.ok(
                cityService.getCityById(id)
        );
    }

    // ================= GET ALL =================

    @GetMapping
    public ResponseEntity<Page<CityResponse>> getAllCities(

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "20")
            int size,

            @RequestParam(defaultValue = "name")
            String sortBy,

            @RequestParam(defaultValue = "asc")
            String sortDirection
    ) {

        Sort sort = Sort.by(
                Sort.Direction.fromString(sortDirection),
                sortBy
        );

        Pageable pageable = PageRequest.of(
                page,
                size,
                sort
        );

        return ResponseEntity.ok(
                cityService.getAllCities(pageable)
        );
    }

    // ================= UPDATE =================

    @PutMapping("/{id}")
    public ResponseEntity<CityResponse> updateCity(

            @PathVariable Long id,

            @Valid
            @RequestBody CityRequest request
    ) throws Exception {

        return ResponseEntity.ok(
                cityService.updateCity(id, request)
        );
    }

    // ================= DELETE =================

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteCity(
            @PathVariable Long id)
            throws Exception {

        cityService.deleteCity(id);

        return ResponseEntity.ok(
                new ApiResponse(
                        "City deleted successfully"
                )
        );
    }

    // ================= SEARCH =================

    @GetMapping("/search")
    public ResponseEntity<Page<CityResponse>> searchCities(

            @RequestParam String keyword,

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "20")
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size
        );

        return ResponseEntity.ok(
                cityService.searchCities(
                        keyword,
                        pageable
                )
        );
    }

    // ================= COUNTRY CODE =================

    @GetMapping("/country/{countryCode}")
    public ResponseEntity<Page<CityResponse>> getCitiesByCountryCode(

            @PathVariable String countryCode,

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "20")
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size
        );

        return ResponseEntity.ok(
                cityService.getCitiesByCountryCode(
                        countryCode.toUpperCase(),
                        pageable
                )
        );
    }
}