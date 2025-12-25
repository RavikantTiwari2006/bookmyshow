package com.rkt.bookmyshow.Repository;

import com.rkt.bookmyshow.Model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<Movie,Long> {
   List<Movie> findByLanguage (String language);
    List<Movie> findByGenere (String genere);
    List<Movie> findByTitle (String title);
}
