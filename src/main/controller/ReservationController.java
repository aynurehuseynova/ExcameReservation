package com.example.demo.controller;

import com.example.demo.service.ReservationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @PostMapping
    public String reserve(Long userId, Long bookId){

        return reservationService.reserveBook(userId, bookId);

    }
}