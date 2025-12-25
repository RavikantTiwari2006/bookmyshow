package com.rkt.bookmyshow.Repository;

import com.rkt.bookmyshow.Model.Booking;
import com.rkt.bookmyshow.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findByEmail(String email);
    Booking existsByEmail(String email);

}
