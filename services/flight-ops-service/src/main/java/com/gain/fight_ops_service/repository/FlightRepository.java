package com.gain.fight_ops_service.repository;
import com.gain.enums.FlightStatus;
import com.gain.fight_ops_service.model.Flight;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface FlightRepository extends JpaRepository<Flight, Long> {

    // Find by Flight Number
    Optional<Flight> findByFlightNumber(String flightNumber);

    // Check duplicate Flight Number
    boolean existsByFlightNumber(String flightNumber);
    boolean existsByFlightNumberAndIdNot(String flightNumber, Long id);
     Optional<Flight> findByAirlineIdAndId(Long airlineId, Long id);

    // Search by Airline
    Page<Flight> findByAirlineId(Long airlineId, Pageable pageable);

    @Query(""
            + "SELECT f "
            + "FROM Flight f "
            + "WHERE f.airlineId = :airlineId "
            + "AND (:departureAirportId IS NULL OR f.departureAirportId = :departureAirportId) "
            + "AND (:arrivalAirportId IS NULL OR f.arrivalAirportId = :arrivalAirportId)"


    )
    Page<Flight> findByAirlineId(@Param("airlineId") Long airlineId,
            @Param("departureAirportId") Long departureAirportId,
            @Param("arrivalAirportId") Long arrivalAirportId,
            Pageable pageable);

    // Search by Status
    Page<Flight> findByStatus(FlightStatus Status, Pageable pageable);
}