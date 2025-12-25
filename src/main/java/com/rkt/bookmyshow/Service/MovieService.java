package com.rkt.bookmyshow.Service;

import com.rkt.bookmyshow.DTO.Moviedto;
import com.rkt.bookmyshow.Model.Movie;
import com.rkt.bookmyshow.Repository.MovieRepository;
import com.rkt.bookmyshow.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;

    public Moviedto createMovie(Moviedto moviedto){
        Movie movie = mapToEntity(moviedto);
        Movie savedMovie = movieRepository.save(movie);
        return maptodto(savedMovie);
    }

    public Moviedto maptodto(Movie movie){
        Moviedto moviedto = new Moviedto();
        moviedto.setId(movie.getId());
        moviedto.setTitle(movie.getTitle());
        moviedto.setDescription(movie.getDescription());
        moviedto.setLanguage(movie.getLanguage());
        moviedto.setGenere(movie.getGenere());
        moviedto.setDurationMins(movie.getDurationMins());
        moviedto.setRealeaseDate(movie.getReleaseDate());
        moviedto.setPosterUrl(movie.getPosterUrl());
        return moviedto;
    }

    public Movie mapToEntity(Moviedto moviedto){
        Movie movie = new Movie();
        movie.setTitle(moviedto.getTitle());
        movie.setDescription(moviedto.getDescription());
        movie.setLanguage(moviedto.getLanguage());
        movie.setGenere(moviedto.getGenere());
        movie.setDurationMins(moviedto.getDurationMins());
        movie.setReleaseDate(moviedto.getRealeaseDate());
        movie.setPosterUrl(moviedto.getPosterUrl());
        return movie;
    }

    public Moviedto getMovieById(Long id){
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found"));
        return maptodto(movie);
    }

    public List<Moviedto> getAllMovie(){
        return movieRepository.findAll().stream()
                .map(this::maptodto)
                .collect(Collectors.toList());
    }

    public List<Moviedto> getMovieByLanguage(String language){
        return movieRepository.findByLanguage(language).stream()
                .map(this::maptodto)
                .collect(Collectors.toList());
    }

    public List<Moviedto> getMovieByTitle(String title){
        return movieRepository.findByTitle(title).stream()
                .map(this::maptodto)
                .collect(Collectors.toList());
    }

    public List<Moviedto> getMovieByGenere(String genere){
        return movieRepository.findByGenere(genere).stream()
                .map(this::maptodto)
                .collect(Collectors.toList());
    }

    public void deleteMovie(Long id){
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found"));
        movieRepository.delete(movie);
    }

    public Moviedto updateMovie(Long id, Moviedto moviedto){
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found"));
        movie.setTitle(moviedto.getTitle());
        movie.setDescription(moviedto.getDescription());
        movie.setLanguage(moviedto.getLanguage());
        movie.setGenere(moviedto.getGenere());
        movie.setDurationMins(moviedto.getDurationMins());
        movie.setReleaseDate(moviedto.getRealeaseDate());
        movie.setPosterUrl(moviedto.getPosterUrl());
        Movie updatedMovie = movieRepository.save(movie);
        return maptodto(updatedMovie);
    }
}

