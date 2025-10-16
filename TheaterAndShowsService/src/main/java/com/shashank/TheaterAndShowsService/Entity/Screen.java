package com.shashank.TheaterAndShowsService.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Entity
@Table(name = "screens")
@Data
@ToString(exclude = "theater")
public class Screen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Enumerated(EnumType.STRING)
    private ScreenType screenType;

    @OneToMany(mappedBy = "screen" , cascade = CascadeType.ALL , orphanRemoval = true)
    @JsonManagedReference
    private List<Seat> screenSeats;

    @ManyToOne
    @JoinColumn(name = "theater_id")
    @JsonBackReference
    private Theater theater;

    public Screen() {
    }

    public Screen(int id, ScreenType screenType, List<Seat> screenSeats) {
        this.id = id;
        this.screenType = screenType;
        this.screenSeats = screenSeats;
    }

    public void setTheater(Theater theater) {
        this.theater = theater;
    }

    public List<Seat> getScreenSeats() {
        return screenSeats;
    }

    public void setScreenSeats(List<Seat> screenSeats) {
        this.screenSeats = screenSeats;
    }

    public void addSeats(Seat seat) {
        screenSeats.add(seat);
    }
}
