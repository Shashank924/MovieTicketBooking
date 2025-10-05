package com.shashank.TheaterAndShowsService.Entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "screens")
public class Screen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Enumerated(EnumType.STRING)
    private ScreenType screenType;

    @OneToMany(mappedBy = "screen" , cascade = CascadeType.ALL , orphanRemoval = true)
    private List<Seat> screenSeats;

    public Screen() {
    }

    public Screen(int id, ScreenType screenType, List<Seat> screenSeats) {
        this.id = id;
        this.screenType = screenType;
        this.screenSeats = screenSeats;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public ScreenType getScreenType() {
        return screenType;
    }

    public void setScreenType(ScreenType screenType) {
        this.screenType = screenType;
    }

    public List<Seat> getScreenSeats() {
        return screenSeats;
    }

    public void setScreenSeats(List<Seat> screenSeats) {
        this.screenSeats = screenSeats;
    }
}
