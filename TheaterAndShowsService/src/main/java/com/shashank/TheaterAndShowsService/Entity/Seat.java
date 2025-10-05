package com.shashank.TheaterAndShowsService.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "seats_table")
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
    private Screen screen;

    public Seat() {
    }

    public Seat(int id, int row, int column, SeatCategory seatCategory) {
        this.id = id;
        this.row = row;
        this.column = column;
        this.seatCategory = seatCategory;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getRowNumber() {
        return row;
    }

    public void setRowNumber(int row) {
        this.row = row;
    }

    public int getColumnNumber() {
        return column;
    }

    public void setColumnNumber(int column) {
        this.column = column;
    }

    public SeatCategory getSeatCategory() {
        return seatCategory;
    }

    public void setSeatCategory(SeatCategory seatCategory) {
        this.seatCategory = seatCategory;
    }

}
