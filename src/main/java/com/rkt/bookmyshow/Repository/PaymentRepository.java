package com.rkt.bookmyshow.Repository;


import com.rkt.bookmyshow.Model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment,Long> {
    Optional<Payment> findByTransactionId (String transactionId);
}
