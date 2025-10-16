package com.shashank.TheaterAndShowsService.Dto.WrapperDto;

import com.shashank.TheaterAndShowsService.Dto.RequestDto.ShowRequestDTO;
import lombok.Data;

import java.util.List;

@Data
public class ShowListRequestDTO {
    private List<ShowRequestDTO> shows;

    public List<ShowRequestDTO> getShows() {
        return shows;
    }

    public void setShows(List<ShowRequestDTO> shows) {
        this.shows = shows;
    }
}
