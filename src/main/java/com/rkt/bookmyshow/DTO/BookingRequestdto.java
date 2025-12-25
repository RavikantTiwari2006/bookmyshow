package com.rkt.bookmyshow.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingRequestdto {

    public Long userId;
    public Long showId;
    private List<Long> seatIds;
    private String paymentMethod;

}