package com.shashank.TheaterAndShowsService.Dto.ResponseDto;

import com.shashank.TheaterAndShowsService.Entity.Movie;
import lombok.Data;

import java.util.Date;

@Data
public class ShowResponseDTO {

    private int showId;
    private Date startTime;
    private Movie movie;

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }
}
