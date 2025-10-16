package com.shashank.TheaterAndShowsService.Controller;

import com.shashank.TheaterAndShowsService.Dto.RequestDto.ScreenRequestDTO;
import com.shashank.TheaterAndShowsService.Dto.RequestDto.TheaterRequestDTO;
import com.shashank.TheaterAndShowsService.Dto.ResponseDto.ScreenResponseDTO;
import com.shashank.TheaterAndShowsService.Dto.ResponseDto.TheaterResponseDTO;
import com.shashank.TheaterAndShowsService.Service.TheaterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/theater")
public class TheaterController {

    @Autowired
    private TheaterService theaterService;

    @PostMapping("/add")
    public ResponseEntity<TheaterResponseDTO> addTheater(@RequestBody TheaterRequestDTO dto) {
        TheaterResponseDTO response = theaterService.addTheater(dto);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("add-screens/{id}")
    public ResponseEntity<ScreenResponseDTO> addScreens(@PathVariable int id ,
                                                        @RequestBody ScreenRequestDTO dto) {

        ScreenResponseDTO response = theaterService.addScreens(id , dto);
        return ResponseEntity.ok(response);
    }
}
