package com.foodiefix.controller;

import com.foodiefix.entity.Reservation;
import com.foodiefix.service.ReservationService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping
    public ResponseEntity<Page<Reservation>> getReservations(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return new ResponseEntity<>(reservationService.getReservations(pageable), HttpStatus.OK);
    }

    @PostMapping
    @PreAuthorize("hasRole('MANAGER') or hasRole('RECEPTIONIST')")
    public ResponseEntity<Reservation> create(@RequestBody Reservation reservation) {
        Reservation created = reservationService.createReservation(reservation);
        return new ResponseEntity<>(created, HttpStatus.OK);
    }

    @PatchMapping("/{id}/seat")
    @PreAuthorize("hasRole('MANAGER') or hasRole('RECEPTIONIST')")
    public ResponseEntity<Reservation> seat(@PathVariable Long id) {
        Reservation seated = reservationService.seatGuest(id);
        return new ResponseEntity<>(seated, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('MANAGER') or hasRole('RECEPTIONIST')")
    public ResponseEntity<Void> cancel(@PathVariable Long id) {
        reservationService.cancelReservation(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
