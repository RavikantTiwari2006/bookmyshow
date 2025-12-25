package com.rkt.bookmyshow.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Userdto {
    private Long id;
    private String email;
    private String name ;
    private String phoneNumber;
}
