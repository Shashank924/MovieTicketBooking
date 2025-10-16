package com.shashank.TheaterAndShowsService.Dto.RequestDto;

import com.shashank.TheaterAndShowsService.Entity.Location;
import com.shashank.TheaterAndShowsService.Entity.Screen;
import com.shashank.TheaterAndShowsService.Entity.Show;

import java.util.ArrayList;
import java.util.List;

public class TheaterRequestDTO {

    private String name;
    private Location location;
    private List<Show> shows;
    private List<Screen> screens;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public List<Show> getShows() {
        return shows;
    }

    public void setShows(List<Show> shows) {
        this.shows = new ArrayList<>();
        this.shows = shows;
    }

    public List<Screen> getScreens() {
        return screens;
    }

    public void setScreens(List<Screen> screens) {
        this.screens = screens;
    }
}
