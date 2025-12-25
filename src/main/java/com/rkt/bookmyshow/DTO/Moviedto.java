package com.rkt.bookmyshow.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Moviedto {
    private Long id;
    private String title;
    private String description;
    private String language;
    private String genere;
    private Integer durationMins;
    private String realeaseDate;
    private String posterUrl;
}
