package com.gain.fight_ops_service.model;

import com.gain.enums.FlightStatus;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;

@Entity
@Table(name = "flights")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EntityListeners(AuditingEntityListener.class)

//It enables Spring Data JPA auditing.
//
//It automatically populates audit fields
//such as createdAt and updatedAt whenever
//an entity is created or modified.
//
//This removes manual timestamp management
//and ensures consistency across the application.
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Example: AI-204, 6E-501
    @Column(nullable = false, unique = true, length = 20)
    private String flightNumber;

    // Reference to Airline Service
    @Column(nullable = false)
    private Long airlineId;

    // Reference to Aircraft
    @Column(nullable = false)
    private Long aircraftId;

    // Reference to Location Service Airport
    @Column(nullable = false)
    private Long departureAirportId;

    // Reference to Location Service Airport
    @Column(nullable = false)
    private Long arrivalAirportId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private FlightStatus status ;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @LastModifiedDate // Har update par change hota hai.
    @Column(nullable = false)
    private Instant updatedAt;
}