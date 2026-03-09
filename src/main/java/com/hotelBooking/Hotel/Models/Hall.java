package com.hotelBooking.Hotel.Models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "halls")
public class Hall {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "hall_id")
    private Long hallId;

    @Column(name = "hall_type")
    private String hallType;

    @Column(name = "hall_price")
    private int hallPrice;

    @Column(name = "hall_picture")
    private String hallPicture;

    @Column(name = "hall_status")
    private String hallStatus;

    @OneToMany(mappedBy = "hall", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Bookings> bookings;

    public Long getHallId() {
        return hallId;
    }

    public void setHallId(Long hallId) {
        this.hallId = hallId;
    }

    public String getHallType() {
        return hallType;
    }

    public void setHallType(String hallType) {
        this.hallType = hallType;
    }

    public int getHallPrice() {
        return hallPrice;
    }

    public void setHallPrice(int hallPrice) {
        this.hallPrice = hallPrice;
    }

    public String getHallStatus() {
        return hallStatus;
    }

    public void setHallStatus(String hallStatus) {
        this.hallStatus = hallStatus;
    }

    public String getHallPicture() {
        return hallPicture;
    }

    public void setHallPicture(String hallPicture) {
        this.hallPicture = hallPicture;
    }

    public List<Bookings> getBookings() {
        return bookings;
    }

    public void setBookings(List<Bookings> bookings) {
        this.bookings = bookings;
    }
}