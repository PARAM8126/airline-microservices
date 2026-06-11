package com.gain.embeddable;


import jakarta.persistence.Embeddable;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@Embeddable

public class Address {

    private String street;
    private String postalCode;

}
