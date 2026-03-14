package com.example.demo.service;

import com.example.demo.entity.*;
import com.example.demo.repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ReservationService {

    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final ReservationRepository reservationRepository;

    public ReservationService(UserRepository userRepository,
                              BookRepository bookRepository,
                              ReservationRepository reservationRepository) {
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
        this.reservationRepository = reservationRepository;
    }

    public String reserveBook(Long userId, Long bookId){

        User user = userRepository.findById(userId).orElseThrow();
        Book book = bookRepository.findById(bookId).orElseThrow();

        if(!user.isActive()){
            return "User not active";
        }

        if(book.getStock() <= 0){
            return "Book not available";
        }

        if(reservationRepository.findByUserId(userId).size() >= 3){
            return "User already has 3 books";
        }

        Reservation reservation = new Reservation();
        reservation.setUserId(userId);
        reservation.setBookId(bookId);
        reservation.setStatus("PENDING");
        reservation.setCreatedAt(LocalDateTime.now());

        reservationRepository.save(reservation);

        return "Reservation created";
    }
}