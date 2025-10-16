package com.shashank.TheaterAndShowsService.Service;

import com.shashank.TheaterAndShowsService.Entity.Movie;
import com.shashank.TheaterAndShowsService.Repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;

    public Movie addMovie(Movie movie) {
        return movieRepository.save(movie);
    }
}
