package com.shashank.TheaterAndShowsService.Repository;

import com.shashank.TheaterAndShowsService.Entity.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShowRepository extends JpaRepository<Show, Integer> {

}
