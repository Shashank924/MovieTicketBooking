package com.shashank.TheaterAndShowsService.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

@Entity
@Table(name = "seats_table")
@Data
@ToString(exclude = "screen")
public class Seat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "seat_row")
    private int row;

    @Column(name = "seat_column")
    private int column;

    @Enumerated(EnumType.STRING)
    private SeatCategory seatCategory;

    @ManyToOne
    @JoinColumn(name = "screen_id")
    @JsonBackReference
    private Screen screen;

    public Seat() {
    }

    public Seat(int id, int row, int column, SeatCategory seatCategory , Screen screen) {
        this.id = id;
        this.row = row;
        this.column = column;
        this.seatCategory = seatCategory;
        this.screen = screen;
    }

    public Screen getScreen() {
        return screen;
    }

    public void setScreen(Screen screen) {
        this.screen = screen;
    }
}
