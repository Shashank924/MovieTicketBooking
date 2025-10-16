package com.shashank.TheaterAndShowsService.Dto.ResponseDto;

import com.shashank.TheaterAndShowsService.Entity.Screen;

import java.util.ArrayList;
import java.util.List;

public class ScreenResponseDTO {
    private int id;
    private List<Screen> screens = new ArrayList<>();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<Screen> getScreens() {
        return screens;
    }

    public void setScreens(List<Screen> screens) {
        this.screens = screens;
    }
}
