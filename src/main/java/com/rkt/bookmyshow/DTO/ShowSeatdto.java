package com.rkt.bookmyshow.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShowSeatdto {
    private Long id;
    private Seatdto seat;
    private String status;
    private String seatnumber;
    private String seattype;
    private Double price;


}
