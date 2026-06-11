package com.gain.embeddable;
import jakarta.persistence.Embeddable;

import lombok.*;
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Embeddable
public class GeoCode {


    private Double latitude;
    private Double longitude;
}
