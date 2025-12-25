package com.rkt.bookmyshow.DTO;

import com.rkt.bookmyshow.Model.Screen;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Theaterdto {
    private Long id;
    private String name;
    private String address;
    private String city;
    private Integer totalScreen;
    private List<Screen> screen;

}
