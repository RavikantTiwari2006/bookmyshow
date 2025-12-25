package com.rkt.bookmyshow.Service;

import com.rkt.bookmyshow.DTO.*;
import com.rkt.bookmyshow.Model.Movie;
import com.rkt.bookmyshow.Model.Screen;
import com.rkt.bookmyshow.Model.Show;
import com.rkt.bookmyshow.Model.ShowSeat;
import com.rkt.bookmyshow.Repository.MovieRepository;
import com.rkt.bookmyshow.Repository.ScreenRepository;
import com.rkt.bookmyshow.Repository.ShowRepository;
import com.rkt.bookmyshow.Repository.ShowSeatRepository;
import com.rkt.bookmyshow.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ShowService {
    @Autowired
    private MovieRepository movieRepository;
    @Autowired
    private ScreenRepository screenRepository;
    @Autowired
    private ShowRepository showRepository;
    @Autowired
    private ShowSeatRepository showSeatRepository;
    public Showdto createShow(Showdto showdto){
        Show show = new Show();
        Movie movie = movieRepository.findById(showdto.getMovie().getId())
                .orElseThrow(()->new ResourceNotFoundException("Movie not found"));
        Screen screen = screenRepository.findById(showdto.getScreen().getId())
                .orElseThrow(()->new ResourceNotFoundException("Movie not found"));
        show.setMovie(movie);
        show.setScreen(screen);
        show.setStartTime(showdto.getStartTime());
        show.setEndTime(showdto.getEndTime());
        Show savedShow = showRepository.save(show);
        List<ShowSeat> availableSeats = showSeatRepository.findByShowIdAndStatus(savedShow.getId(), "AVAILABLE");
        return maptodto(savedShow,availableSeats);
    }
    public Showdto getShowById(Long id){
    Show show = showRepository.findById(id)
            .orElseThrow(()->new ResourceNotFoundException("Show not found"));
    List<ShowSeat> available = showSeatRepository.findByShowIdAndStatus(show.getId(),"AVAILABLE");
        return maptodto(show,available);
    }
    public List<Showdto> getAllShow(){
        List<Show> shows = showRepository.findAll();
        return shows.stream()
                .map(show -> {
                    List<ShowSeat> availableseat = showSeatRepository.findByShowIdAndStatus(show.getId(),"AVAILABLE");
                    return maptodto(show,availableseat);
                })
                .collect(Collectors.toList());
    }
    public List<Showdto> getByMovie(Long movieId){
        List<Show> shows = showRepository.findByMovie_Id(movieId);
        return shows.stream()
                .map(show -> {
                    List<ShowSeat> availableseat = showSeatRepository.findByShowIdAndStatus(show.getId(),"AVAILABLE");
                    return maptodto(show,availableseat);
                })
                .collect(Collectors.toList());
    }
    public List<Showdto> getAllMovieAndCity(Long movieId, String city){
        List<Show> shows = showRepository.findByMovie_IdAndScreen_Theater_City(movieId,city);
        return shows.stream()
                .map(show -> {
                    List<ShowSeat> availableseat = showSeatRepository.findByShowIdAndStatus(show.getId(),"AVAILABLE");
                    return maptodto(show,availableseat);
                })
                .collect(Collectors.toList());
    }
    public List<Showdto> getAllByTimeRange(LocalDateTime startTime , LocalDateTime endTime){
        List<Show> shows = showRepository.findByStartTimeBetween(startTime,endTime);
        return shows.stream()
                .map(show -> {
                    List<ShowSeat> availableseat = showSeatRepository.findByShowIdAndStatus(show.getId(),"AVAILABLE");
                    return maptodto(show,availableseat);
                })
                .collect(Collectors.toList());
    }
    private Showdto maptodto(Show show, List<ShowSeat> availableseats){
        Showdto showdto = new Showdto();
        showdto.setId(show.getId());
        showdto.setStartTime(show.getStartTime());
        showdto.setEndTime(show.getEndTime());

        showdto.setMovie(new Moviedto(
                show.getMovie().getId(),
                show.getMovie().getTitle(),
                show.getMovie().getDescription(),
                show.getMovie().getLanguage(),
                show.getMovie().getGenere(),
                show.getMovie().getDurationMins(),
                show.getMovie().getReleaseDate(),
                show.getMovie().getPosterUrl()
        ));

        Theaterdto theaterDto=new Theaterdto(
                show.getScreen().getTheater().getId(),
                show.getScreen().getTheater().getName(),
                show.getScreen().getTheater().getAddress(),
                show.getScreen().getTheater().getCity(),
                show.getScreen().getTheater().getTotalScreen(),
                show.getScreen().getTheater().getScreen()
        );
        showdto.setScreen(new Screendto(
                show.getScreen().getId(),
                show.getScreen().getName(),
                show.getScreen().getTotalSeats(),
                theaterDto
        ));
        List<ShowSeatdto> seatdtos=  availableseats.stream()
                .map(seat->{
                    ShowSeatdto seatDto=new ShowSeatdto();
                    seatDto.setId(seat.getId());
                    seatDto.setStatus(seat.getStatus());
                    seatDto.setPrice(seat.getPrice());

                    Seatdto baseSeatDto=new Seatdto();
                    baseSeatDto.setId(seat.getSeat().getId());
                    baseSeatDto.setSeatNumber(seat.getSeat().getSeatNumber());
                    baseSeatDto.setSeatType(seat.getSeat().getSeatType());
                    seatDto.setSeat(baseSeatDto);

                    return seatDto;
                })
                .collect(Collectors.toList());
                showdto.setAvailableSeat(seatdtos);

        return showdto;
    }
}
