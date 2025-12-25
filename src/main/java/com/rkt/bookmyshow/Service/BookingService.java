package com.rkt.bookmyshow.Service;

import com.rkt.bookmyshow.DTO.*;
import com.rkt.bookmyshow.Model.*;
import com.rkt.bookmyshow.Repository.BookingRepository;
import com.rkt.bookmyshow.Repository.ShowRepository;
import com.rkt.bookmyshow.Repository.ShowSeatRepository;
import com.rkt.bookmyshow.Repository.UserRepository;
import com.rkt.bookmyshow.exception.ResourceNotFoundException;
import com.rkt.bookmyshow.exception.SeatUnavailableException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class BookingService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ShowRepository showRepository;
    @Autowired
    private ShowSeatRepository showSeatRepository;
    @Autowired
    private BookingRepository bookingRepository;
    @Transactional
    public Bookingdto createBooking(BookingRequestdto bookingRequest){
        User user= userRepository.findById(bookingRequest.getUserId())
                .orElseThrow(()->new ResourceNotFoundException("User Not Found"));

        Show show = showRepository.findById(bookingRequest.getShowId())
                .orElseThrow(()->new ResourceNotFoundException("Show Not Found"));
        List<ShowSeat> SelectedSeats = showSeatRepository.findAllById(bookingRequest.getSeatIds());
        for(ShowSeat seat:SelectedSeats){
            if(!"AVALAIBLE".equals(seat.getStatus()))
            {
                throw  new SeatUnavailableException("Seat "+seat.getSeat().getSeatNumber()+" is not available");
            }
            seat.setStatus("LOCKED");
        }
        showSeatRepository.saveAll(SelectedSeats);
        Double totalAmount = SelectedSeats.stream()
                .mapToDouble(ShowSeat::getPrice)
                .sum();

        Payment payment = new Payment();
        payment.setAmount(totalAmount);
        payment.setPaymenttime(LocalDateTime.now());
        payment.setPaymentMethod(bookingRequest.getPaymentMethod());
        payment.setStatus("BOOKED");
        payment.setTransactionId(UUID.randomUUID().toString());

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setShow(show);
        booking.setBookingTime(LocalDateTime.now());
        booking.setStatus("CONFIRMED");
        booking.setTotalAmount(totalAmount);
        booking.setBookingNumber(UUID.randomUUID().toString());
        booking.setPayment(payment);

        Booking savebooking = bookingRepository.save(booking);
            SelectedSeats.forEach(seat->
            {
                seat.setStatus("BOOKED");
                seat.setBooking(savebooking);
        });
            showSeatRepository.saveAll(SelectedSeats);
        return maptoBookingdto(savebooking,SelectedSeats);
    }
    public Bookingdto getBookingById(Long id){
        Booking booking=bookingRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Booking Not Found"));
        List<ShowSeat> seats = showSeatRepository.findAll()
                .stream()
                .filter(seat ->seat.getBooking()!=null&&seat.getBooking().getId().equals(booking.getId()))
                .collect(Collectors.toList());
        return maptoBookingdto(booking,seats);
    }
    private Bookingdto getBookingByNumber(String bookingNumber){
        Booking booking=bookingRepository.findByBookingNumber(bookingNumber)
                .orElseThrow(()->new ResourceNotFoundException("Booking Not Found"));
        List<ShowSeat> seats = showSeatRepository.findAll()
                .stream()
                .filter(seat ->seat.getBooking()!=null&&seat.getBooking().getId().equals(booking.getId()))
                .collect(Collectors.toList());
        return maptoBookingdto(booking,seats);
    }
    private List<Bookingdto> getBookingByUserId(Long userId){
    List<Booking> bookings = bookingRepository.findByUserId(userId);
        return bookings.stream()
                .map(booking -> {
                    List<ShowSeat> seats = showSeatRepository.findAll()
                            .stream()
                            .filter(seat ->seat.getBooking()!=null&&seat.getBooking().getId().equals(booking.getId()))
                            .collect(Collectors.toList());
                    return maptoBookingdto(booking,seats);
                })
                .collect(Collectors.toList());
    }
    @Transactional
public Bookingdto cancelBooking(Long id){
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Booking Not Found "));
        booking.setStatus("CANCELLED");
        List<ShowSeat> seats = showSeatRepository.findAll()
                .stream()
                .filter(seat ->seat.getBooking()!=null&&seat.getBooking().getId().equals(booking.getId()))
                .collect(Collectors.toList());
        seats.forEach(seat-> {
                    seat.setStatus("AVAILABLE");
                    seat.setBooking(null);
                });
        if(booking.getPayment()!=null){
            booking.getPayment().setStatus("REFUNDED");
        }
        Booking updateBooking = bookingRepository.save(booking);
        showSeatRepository.saveAll(seats);
    return maptoBookingdto(updateBooking,seats);
}
    private Bookingdto maptoBookingdto(Booking booking, List<ShowSeat> seats){
        Bookingdto bookingdto = new Bookingdto();
        bookingdto.setId(booking.getId());
        bookingdto.setBookingNumber(booking.getBookingNumber());
        bookingdto.setBookingTime(booking.getBookingTime());
        bookingdto.setStatus(bookingdto.getStatus());
        bookingdto.setTotalAmount(booking.getTotalAmount());

        Userdto userdto = new Userdto();
        userdto.setId(booking.getUser().getId());
        userdto.setName(booking.getUser().getName());
        userdto.setEmail(booking.getUser().getEmail());
        userdto.setPhoneNumber(booking.getUser().getPhoneNumber());
        bookingdto.setUser(userdto);

        Showdto showdto = new Showdto();
        showdto.setId(booking.getShow().getId());
        showdto.setStartTime(booking.getShow().getStartTime());
        showdto.setEndTime(booking.getShow().getEndTime());

        Moviedto moviedto = new Moviedto();
        moviedto.setId(booking.getShow().getMovie().getId());
        moviedto.setTitle(booking.getShow().getMovie().getTitle());
        moviedto.setDescription(booking.getShow().getMovie().getDescription());
        moviedto.setLanguage(booking.getShow().getMovie().getLanguage());
        moviedto.setGenere(booking.getShow().getMovie().getGenere());
        moviedto.setDurationMins(booking.getShow().getMovie().getDurationMins());
        moviedto.setRealeaseDate(booking.getShow().getMovie().getReleaseDate());
        moviedto.setPosterUrl(booking.getShow().getMovie().getPosterUrl());

        Screendto screendto = new Screendto();
        screendto.setId(booking.getShow().getScreen().getId());
        screendto.setName(booking.getShow().getScreen().getName());
        screendto.setTotalSeats(booking.getShow().getScreen().getTotalSeats());

        Theaterdto theaterdto = new Theaterdto();
        theaterdto.setId(bookingdto.getShow().getScreen().getTheater().getId());
        theaterdto.setName(bookingdto.getShow().getScreen().getTheater().getName());
        theaterdto.setAddress(bookingdto.getShow().getScreen().getTheater().getAddress());
        theaterdto.setCity(bookingdto.getShow().getScreen().getTheater().getCity());
        theaterdto.setTotalScreen(bookingdto.getShow().getScreen().getTheater().getTotalScreen());

        screendto.setTheater(theaterdto);
        showdto.setScreen(screendto);
        bookingdto.setShow(showdto);

        List<ShowSeatdto> seatDtos=seats.stream()
                .map(seat->{
                    ShowSeatdto seatDto=new ShowSeatdto();
                    seatDto.setId(seat.getId());
                    seatDto.setStatus(seat.getStatus());
                    seatDto.setPrice(seat.getPrice());

                    Seatdto baseSeatDto=new Seatdto();
                    baseSeatDto.setId(seat.getSeat().getId());
                    baseSeatDto.setSeatNumber(seat.getSeat().getSeatNumber());
                    baseSeatDto.setSeatType(seat.getSeat().getSeatType());
                    baseSeatDto.setBasePrice(seat.getSeat().getBasePrice());
                    seatDto.setSeat(baseSeatDto);
                    return seatDto;
                })
                .collect(Collectors.toList());
                bookingdto.setSeat(seatDtos);
                if(booking.getPayment()!=null){
                    Paymentdto paymentdto = new Paymentdto();
                    paymentdto.setId(booking.getPayment().getId());
                    paymentdto.setAmount(booking.getPayment().getAmount());
                    paymentdto.setPaymentMethod(booking.getPayment().getPaymentMethod());
                    paymentdto.setPaymenttime(booking.getPayment().getPaymenttime());
                    paymentdto.setStatus(booking.getPayment().getStatus());
                    paymentdto.setTransactionId(booking.getPayment().getTransactionId());

                    bookingdto.setPayment(paymentdto);
                }

        return bookingdto;
    }
}
