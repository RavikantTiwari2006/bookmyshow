package com.rkt.bookmyshow.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name="booking")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false,unique = true)
    private String bookingNumber;
    @Column(nullable = false,unique = true)
    private LocalDateTime bookingTime;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    @ManyToOne
    @JoinColumn(name = "show_id")
    private Show show;
    @Column(nullable = false)
    private String status;
    @Column(nullable = false)
    private Double totalAmount;
    @OneToMany(mappedBy = "booking",cascade = CascadeType.ALL)
   private List<ShowSeat> showseat;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "payment_id")
    private Payment payment;
}
