package com.rkt.bookmyshow.Repository;

import com.rkt.bookmyshow.Model.Payment;
import com.rkt.bookmyshow.Model.Screen;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ScreenRepository extends JpaRepository<Screen,Long> {
    Optional<Payment> findByTheaterId (String theaterId);
}
