package com.shashank.TheaterAndShowsService.Service;

import com.shashank.TheaterAndShowsService.Dto.RequestDto.ScreenRequestDTO;
import com.shashank.TheaterAndShowsService.Dto.RequestDto.ShowRequestDTO;
import com.shashank.TheaterAndShowsService.Dto.RequestDto.TheaterRequestDTO;
import com.shashank.TheaterAndShowsService.Dto.ResponseDto.ScreenResponseDTO;
import com.shashank.TheaterAndShowsService.Dto.ResponseDto.TheaterResponseDTO;
import com.shashank.TheaterAndShowsService.Entity.Screen;
import com.shashank.TheaterAndShowsService.Entity.Seat;
import com.shashank.TheaterAndShowsService.Entity.Theater;
import com.shashank.TheaterAndShowsService.Repository.TheaterRepository;
import jakarta.persistence.EntityNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.logging.Logger;

@Service
public class TheaterService {

    @Autowired
    private TheaterRepository theaterRepository;

    @Autowired
    private ModelMapper modelMapper;

    public TheaterResponseDTO addTheater(TheaterRequestDTO dto) {

        Theater newTheater = new Theater();
        modelMapper.map(dto , newTheater);

        Theater savedTheater = theaterRepository.save(newTheater);

        TheaterResponseDTO response = new TheaterResponseDTO();
        modelMapper.map(savedTheater , response);

        return response;
    }

    public ScreenResponseDTO addScreens(int id , ScreenRequestDTO dto) {

        Theater fetchedTheater = theaterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No Theater Found"));

        for(Screen screen : dto.getScreens()) {
            screen.setTheater(fetchedTheater);

            for(Seat seat : screen.getScreenSeats()) {
                seat.setScreen(screen);
            }
        }

        for(Screen screen : dto.getScreens()) {
            fetchedTheater.addScreen(screen);
        }

        fetchedTheater.getScreens().addAll(dto.getScreens());

        Theater savedTheater = theaterRepository.save(fetchedTheater);

        System.out.println(savedTheater);

        ScreenResponseDTO response = new ScreenResponseDTO();
        modelMapper.map(savedTheater , response);

        return response;
    }
}
