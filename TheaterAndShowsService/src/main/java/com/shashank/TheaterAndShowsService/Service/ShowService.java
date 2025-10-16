package com.shashank.TheaterAndShowsService.Service;

import com.shashank.TheaterAndShowsService.Dto.RequestDto.ShowRequestDTO;
import com.shashank.TheaterAndShowsService.Dto.ResponseDto.ShowResponseDTO;
import com.shashank.TheaterAndShowsService.Dto.WrapperDto.ShowListRequestDTO;
import com.shashank.TheaterAndShowsService.Entity.Movie;
import com.shashank.TheaterAndShowsService.Entity.Screen;
import com.shashank.TheaterAndShowsService.Entity.Show;
import com.shashank.TheaterAndShowsService.Entity.Theater;
import com.shashank.TheaterAndShowsService.Repository.MovieRepository;
import com.shashank.TheaterAndShowsService.Repository.ScreenRepository;
import com.shashank.TheaterAndShowsService.Repository.ShowRepository;
import com.shashank.TheaterAndShowsService.Repository.TheaterRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ShowService {

    @Autowired
    private ShowRepository showRepository;

    @Autowired
    private TheaterRepository theaterRepository;

    @Autowired
    private ScreenRepository screenRepository;

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private ModelMapper modelMapper;

    public List<ShowResponseDTO> addShows(ShowListRequestDTO dto) {

        List<Show> toSaveShows = new ArrayList<>();

        for(ShowRequestDTO showRequestDTO : dto.getShows()) {

            Theater fetchedTheater = theaterRepository.findById(showRequestDTO.getTheaterId()).
                    orElseThrow(() -> new RuntimeException("Theater Not Found"));

            Show newShow = new Show();

            newShow.setStartTime(showRequestDTO.getStartTime());
            newShow.setMovieId(showRequestDTO.getMovieId());
            newShow.setScreenId(showRequestDTO.getScreenId());
            newShow.setTheater(fetchedTheater);

            toSaveShows.add(newShow);
        }

        List<Show> savedShows = showRepository.saveAll(toSaveShows);

        List<ShowResponseDTO> response = new ArrayList<>();

        for(Show show : savedShows) {
            ShowResponseDTO responseDTO = new ShowResponseDTO();
            modelMapper.map(show , responseDTO);

            Movie fetchedMovie = movieRepository.findById(show.getMovieId()).
                    orElseThrow(() -> new RuntimeException("Screen Not Found"));

            responseDTO.setMovie(fetchedMovie);

            response.add(responseDTO);
        }

        return response;
    }

    public void deleteShow(int id) {
        showRepository.deleteById(id);
    }
}
