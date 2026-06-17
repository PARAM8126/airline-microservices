package com.gain.fight_ops_service.model;

import com.gain.enums.FlightStatus;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;

@Entity
@Table(name = "flight_instances")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EntityListeners(AuditingEntityListener.class)
public class FlightInstance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Airline ID
     * Airline lives in airline-core-service
     * Therefore only ID is stored.
     */
    @Column(nullable = false)
    private Long airlineId;

    /**
     * Parent Flight Template
     * One Flight can generate many Flight Instances.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "flight_id", nullable = false)
    private Flight flight;

    /**
     * Airport IDs
     * Airports belong to location-service.
     * Therefore only IDs are stored.
     */
    @Column(nullable = false)
    private Long departureAirportId;

    @Column(nullable = false)
    private Long arrivalAirportId;

    /**
     * Schedule reference.
     * FlightSchedule entity later create karoge.
     */
    @Column(nullable = false)
    private Long scheduleId;

    /**
     * Actual departure date and time.
     */
    @Column(nullable = false)
    private LocalDateTime departureDateTime;

    /**
     * Expected / Actual arrival date and time.
     */
    @Column(nullable = false)
    private LocalDateTime arrivalDateTime;

    /**
     * Total aircraft seats.
     */
    @Column(nullable = false)
    private Integer totalSeats;

    /**
     * Remaining seats available for booking.
     */
    @Column(nullable = false)
    private Integer availableSeats;

    /**
     * Current status of flight instance.
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FlightStatus status;

    /**
     * Minimum days before departure
     * allowed for booking.
     */
    private Integer minAdvanceBookingDays;

    private Integer maxAdvanceBookingDays;

    /**
     * If false,
     * flight is hidden from search results.
     */
    @Builder.Default
    private Boolean isActive = true;

    /**
     * Audit Fields
     */
    @CreatedDate
    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @LastModifiedDate
    @Column(nullable = false)
    private Instant updatedAt;

    /**
     * Returns duration like:
     * 2h 30min
     * 1h
     * 45min
     */
    @Transient
    public String getFormattedDuration() {

        if (departureDateTime == null ||
                arrivalDateTime == null) {
            return null;
        }

        Duration duration = Duration.between(
                departureDateTime,
                arrivalDateTime
        );

        long hours = duration.toHours();
        long minutes = duration.toMinutesPart();

        StringBuilder sb = new StringBuilder();

        if (hours > 0) {
            sb.append(hours)
                    .append("h ");
        }

        if (minutes > 0) {
            sb.append(minutes)
                    .append("min");
        }

        return sb.toString().trim();
    }
}