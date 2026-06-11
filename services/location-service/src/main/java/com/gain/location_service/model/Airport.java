package com.gain.location_service.model;


import  com.fasterxml.jackson.annotation.JsonIgnore;
import com.gain.embeddable.Address;
import com.gain.embeddable.GeoCode;
import jakarta.persistence.*;
import lombok.*;



@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class  Airport {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 3,unique = true)
    private String iataCode;



    @Column(nullable = false, length = 255)
    private String name;

    @Column(name = "time_zone", length = 50)
    private String timeZone;

    @Embedded
    private Address address;

    @Embedded
    private GeoCode geoCode;


    @ManyToOne
    @JsonIgnore
    private City city;


    @JsonIgnore
    @Transient
    public String getDetailedName() {
        if (city != null && city.getCountryCode() != null) {
            return name.toUpperCase() + "/" + city.getCountryCode();
        }
        return name.toUpperCase();
    }


}
