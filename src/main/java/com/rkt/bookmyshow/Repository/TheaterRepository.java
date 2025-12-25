package com.rkt.bookmyshow.Repository;

import com.rkt.bookmyshow.Model.Theater;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TheaterRepository extends JpaRepository<Theater,Long> {
    List<Theater> findByCity(String city);
}
