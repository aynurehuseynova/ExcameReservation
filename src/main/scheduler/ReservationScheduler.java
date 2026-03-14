package com.example.demo.scheduler;

import com.example.demo.entity.Reservation;
import com.example.demo.repository.ReservationRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class ReservationScheduler {

    private final ReservationRepository reservationRepository;

    public ReservationScheduler(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    @Scheduled(fixedRate = 60000)
    public void deleteOldReservations(){

        List<Reservation> list = reservationRepository.findByStatus("PENDING");

        for(Reservation r : list){
            if(r.getCreatedAt().plusHours(2).isBefore(LocalDateTime.now())){
                reservationRepository.delete(r);
            }
        }
    }
}