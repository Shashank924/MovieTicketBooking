package com.shashank.TheaterAndShowsService.Controller;

import com.shashank.TheaterAndShowsService.Dto.ResponseDto.ShowResponseDTO;
import com.shashank.TheaterAndShowsService.Dto.WrapperDto.ShowListRequestDTO;
import com.shashank.TheaterAndShowsService.Service.ShowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/show")
public class ShowController {

    @Autowired
    private ShowService showService;

    @PostMapping("/add")
    public ResponseEntity<List<ShowResponseDTO>> addShow(@RequestBody ShowListRequestDTO dto) {

        List<ShowResponseDTO> response = showService.addShows(dto);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteShow(@PathVariable int id) {
        showService.deleteShow(id);
        return ResponseEntity.ok("Deleted successfully");
    }
}
