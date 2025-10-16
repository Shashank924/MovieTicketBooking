package com.shashank.TheaterAndShowsService.Dto.ResponseDto;

import com.shashank.TheaterAndShowsService.Entity.Location;
import com.shashank.TheaterAndShowsService.Entity.Show;

import java.util.List;

public class TheaterResponseDTO {

    private int id;
    private String name;
    private Location location;
    private List<Show> show;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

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

    public List<Show> getShow() {
        return show;
    }

    public void setShow(List<Show> show) {
        this.show = show;
    }
}
