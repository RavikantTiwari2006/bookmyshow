package com.rkt.bookmyshow.Controller;

import com.rkt.bookmyshow.DTO.BookingRequestdto;
import com.rkt.bookmyshow.DTO.Bookingdto;
import com.rkt.bookmyshow.Service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
  private BookingService bookingService;
  @GetMapping
  public ResponseEntity<Bookingdto> createBooking(@Valid @RequestBody BookingRequestdto bookingRequestdto){

      return new ResponseEntity<>(bookingService.createBooking(bookingRequestdto), HttpStatus.CREATED);
  }
  @PostMapping("/{id}")
    public ResponseEntity<Bookingdto> getBookingById(@PathVariable Long id){
      return ResponseEntity.ok(bookingService.getBookingById(id));
    }
}
