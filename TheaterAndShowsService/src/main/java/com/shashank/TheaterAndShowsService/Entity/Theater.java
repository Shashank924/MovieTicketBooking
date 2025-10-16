package com.shashank.TheaterAndShowsService.Entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "theater")
@Data
public class Theater {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int theaterId;

    private String name;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "location_id")
    private Location location;

    @OneToMany(mappedBy = "theater" , cascade = CascadeType.ALL , orphanRemoval = true)
    private List<Show> shows = new ArrayList<>();

    @OneToMany(mappedBy = "theater" , cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Screen> screens = new ArrayList<>();

    public Theater() {
    }

    public Theater(int theaterId, String name, Location location, List<Show> shows) {
        this.theaterId = theaterId;
        this.name = name;
        this.location = location;
        this.shows = shows;
    }

    public void setScreens(List<Screen> screens) {
        this.screens = screens;
    }

    public List<Screen> getScreens() {
        return screens;
    }

    public void addScreen(Screen screen) {
        screens.add(screen);
    }
}
