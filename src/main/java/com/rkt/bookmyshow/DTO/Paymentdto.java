package com.rkt.bookmyshow.DTO;

import jakarta.persistence.Column;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Paymentdto {
    private Long id;
    private String transactionId;
    private Double amount;
    private LocalDateTime paymenttime;
    private String paymentMethod;
    private String status;
}
