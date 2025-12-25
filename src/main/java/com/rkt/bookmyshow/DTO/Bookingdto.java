package com.rkt.bookmyshow.DTO;

import com.rkt.bookmyshow.Model.Payment;
import com.rkt.bookmyshow.Model.ShowSeat;
import com.rkt.bookmyshow.Model.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Bookingdto {
    private Long id;
    private String bookingNumber;
    private LocalDateTime bookingTime;
    private Userdto user;
    private Showdto show;
    private String status;
    private Double totalAmount;
    private List<ShowSeatdto> seat;
    private Paymentdto payment;

}
