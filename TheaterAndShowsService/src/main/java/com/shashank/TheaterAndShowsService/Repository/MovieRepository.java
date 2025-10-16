package com.shashank.TheaterAndShowsService.Repository;

import com.shashank.TheaterAndShowsService.Entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MovieRepository extends JpaRepository<Movie , Integer> {

}
