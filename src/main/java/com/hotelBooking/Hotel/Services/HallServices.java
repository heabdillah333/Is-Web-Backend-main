package com.hotelBooking.Hotel.Services;

import com.hotelBooking.Hotel.Models.Hall;
import com.hotelBooking.Hotel.Repository.HallRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HallServices {

    @Autowired
    private HallRepository hallRepository;

    public List<Hall> getAllHalls() {
        return hallRepository.findAll();
    }

    public Optional<Hall> getHallById(int hallId) {
        return hallRepository.findById((long) hallId);
    }

    public Hall saveHall(Hall hall) {
        return hallRepository.save(hall);
    }

    public void deleteHall(int hallId) {
        hallRepository.deleteById((long) hallId);
    }
}