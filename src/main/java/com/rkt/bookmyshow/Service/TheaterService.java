package com.rkt.bookmyshow.Service;

import com.rkt.bookmyshow.DTO.Moviedto;
import com.rkt.bookmyshow.DTO.Theaterdto;
import com.rkt.bookmyshow.Model.Movie;
import com.rkt.bookmyshow.Model.Theater;
import com.rkt.bookmyshow.Repository.TheaterRepository;
import com.rkt.bookmyshow.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TheaterService {
    @Autowired
    private TheaterRepository theaterRepository;
    public Theaterdto createTheater(Theaterdto theaterdto){
        Theater theater= maptoentity(theaterdto);
        Theater savedTheater= theaterRepository.save(theater);
        return maptodto(savedTheater);
    }
    public Theaterdto getByTheaterId(Long id){
        Theater theater = theaterRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Theater not Found"));
        return maptodto(theater);
    }
    public List<Theaterdto> getAlltheater(){
        List<Theater> theaters = theaterRepository.findAll();
        return theaters.stream()
                .map(this::maptodto)
                .collect(Collectors.toList());
    }
    public List<Theaterdto> getAlltheaterByCity(String city){
        List<Theater> theaters = theaterRepository.findByCity(city);
        return theaters.stream()
                .map(this::maptodto)
                .collect(Collectors.toList());
    }
    public Theaterdto updateTheater(Long id, Theaterdto theaterdto){
        Theater theater= theaterRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Movie not found"));
        theater.setCity(theaterdto.getCity());
        theater.setAddress(theaterdto.getAddress());
        theater.setName(theaterdto.getName());
        theater.setScreen(theaterdto.getScreen());
        theater.setTotalScreen(theaterdto.getTotalScreen());
        Theater upadatedTheater = theaterRepository.save(theater);
        return maptodto(upadatedTheater);
    }
    public void deleteTheater(Long id){
        Theater theater = theaterRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Theater Not Found"));
        theaterRepository.delete(theater);
    }
    private Theaterdto maptodto(Theater theater){
        Theaterdto theaterdto= new Theaterdto();
        theaterdto.setId(theater.getId());
        theaterdto.setAddress(theater.getAddress());
        theaterdto.setName(theater.getName());
        theaterdto.setScreen(theater.getScreen());
        theaterdto.setTotalScreen(theater.getTotalScreen());
        theaterdto.setCity(theater.getCity());
        return theaterdto;
    }
    private Theater maptoentity(Theaterdto theaterdto){
        Theater theater = new Theater();
        theater.setId(theaterdto.getId());
        theater.setAddress(theaterdto.getAddress());
        theater.setName(theaterdto.getName());
        theater.setScreen(theaterdto.getScreen());
        theater.setTotalScreen(theaterdto.getTotalScreen());
        theater.setCity(theaterdto.getCity());
        return theater;
    }
}
