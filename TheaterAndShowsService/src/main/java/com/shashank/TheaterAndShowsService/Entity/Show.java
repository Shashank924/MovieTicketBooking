package com.shashank.TheaterAndShowsService.Entity;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "shows")
public class Show {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int showId;

    private Date startTime;

    private int movieId;

    private int screenId;

    @ManyToOne
    @JoinColumn(name = "theater_id")
    private Theater theater;

    public Show() {
    }

    public Show(int showId, Date startTime, int screenId, int movieId) {
        this.showId = showId;
        this.startTime = startTime;
        this.screenId = screenId;
        this.movieId = movieId;
    }

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public int getShowId() {
        return showId;
    }

    public void setShowId(int showId) {
        this.showId = showId;
    }

    public int getScreenId() {
        return screenId;
    }

    public void setScreenId(int screenId) {
        this.screenId = screenId;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Theater getTheater() {
        return theater;
    }

    public void setTheater(Theater theater) {
        this.theater = theater;
    }
}
