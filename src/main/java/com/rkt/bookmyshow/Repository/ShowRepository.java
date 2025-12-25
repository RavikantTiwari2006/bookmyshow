package com.rkt.bookmyshow.Repository;

import com.rkt.bookmyshow.Model.Show;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ShowRepository extends JpaRepository<Show,Long> {
    List<Show> findByMovie_Id (Long movieId);
    List<Show> findByScreen_Id (Long screenId);
    List<Show> findByStartTimeBetween (LocalDateTime start, LocalDateTime end);
    List<Show> findByMovie_IdAndScreen_Theater_City(Long movieId, String city);




}
