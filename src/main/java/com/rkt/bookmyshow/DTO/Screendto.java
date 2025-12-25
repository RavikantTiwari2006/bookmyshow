package com.rkt.bookmyshow.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Screendto {
    private Long id;
    private String name;
    private Integer totalSeats;
    private Theaterdto theater;
}
