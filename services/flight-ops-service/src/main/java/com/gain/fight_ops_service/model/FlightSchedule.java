package com.gain.fight_ops_service.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;

import java.util.List;

@Entity
@Table(name = "flight_schedules")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class FlightSchedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "flight_id", nullable = false)
    private Flight flight;

    private Long departureAirportId;

    private Long arrivalAirportId;

    private LocalTime departureTime;


    private LocalTime arrivalTime;


    private LocalDate startDate;


    private LocalDate endDate;

    /**
     * Days on which flight operates
     * Example:
     * MONDAY
     * WEDNESDAY
     * FRIDAY
     */
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "flight_schedule_operating_days",
            joinColumns = @JoinColumn(name = "schedule_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "operating_day")

    private List<DayOfWeek> operatingDays;

    /**
     * Schedule Active / Inactive
     */
    @Builder.Default
    private Boolean isActive = true;
}