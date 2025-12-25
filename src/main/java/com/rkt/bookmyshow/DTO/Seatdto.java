package com.rkt.bookmyshow.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Seatdto {
    private Long id;
    private String seatNumber;
    private String seatType;
    private Double basePrice;
}
