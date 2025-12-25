package com.rkt.bookmyshow.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Showdto {
    private Long id;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Moviedto movie;
    private Screendto screen;
    private List<ShowSeatdto> availableSeat;
}
