package com.tasc.travelapi.controller;

import com.tasc.travelapi.model.Place;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;

@RestController
@RequestMapping("/api/places")
@CrossOrigin(origins = "*")
public class PlaceController {

    @GetMapping("/getAllPlace")
    public List<Place> getAllPlace() {
        return List.of(
                new Place(1L, "Da Nang Beach", "Vietnam", "https://picsum.photos/400/250?1", 4.8),
                new Place(2L, "Nha Trang", "Vietnam", "https://picsum.photos/400/250?2", 4.7),
                new Place(3L, "Bangkok", "Thailand", "https://picsum.photos/400/250?3", 4.6),
                new Place(4L, "Singapore", "Singapore", "https://picsum.photos/400/250?4", 4.9)
        );
    }
}
