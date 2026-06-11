package com.gain.payload.response;


import com.gain.embeddable.Support;
import com.gain.payload.dto.UserDTO;
import lombok.*;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AirlineResponse {

    private Long id;
    private String iataCode;
    private String icaoCode;
    private String name;
    private String alias;
    private String logoUrl;
    private String website;
    private String AirlineStatus;
    private String alliance;




    private Instant  createdAt;
    private Instant updatedAt;

    private Long ownerId;
    private UserDTO owner;
    private Long updateById;


    private CityResponse headquartersCity;
    private Support support;
}
