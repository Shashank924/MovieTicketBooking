package com.shashank.TheaterAndShowsService.Repository;

import com.shashank.TheaterAndShowsService.Entity.Screen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ScreenRepository extends JpaRepository<Screen, Integer> {

}
