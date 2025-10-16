package com.shashank.TheaterAndShowsService.Dto.RequestDto;

import com.shashank.TheaterAndShowsService.Entity.Screen;
import com.shashank.TheaterAndShowsService.Entity.Theater;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
public class ScreenRequestDTO {

    private int id;

    private List<Screen> screens = new ArrayList<>();

    public List<Screen> getScreens() {
        return screens;
    }

    public void setScreens(List<Screen> screens) {
        this.screens = screens;
    }
}
