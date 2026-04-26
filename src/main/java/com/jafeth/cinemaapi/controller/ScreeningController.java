package com.jafeth.cinemaapi.controller;

import com.jafeth.cinemaapi.entity.Screening;
import com.jafeth.cinemaapi.service.ScreeningService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/screenings")
public class ScreeningController {

    // använder service för att hantera affärslogik
    private final ScreeningService screeningService;

    public ScreeningController(ScreeningService screeningService) {
        this.screeningService = screeningService;
    }

    // hämtar screenings
    @GetMapping
    public ResponseEntity<List<Screening>> getScreenings(
            @RequestParam(required = false) Long movieId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(screeningService.getScreenings(movieId, date));
    }

    //skapar en ny screening
    @PostMapping
    public ResponseEntity<Screening> createScreening(@RequestBody Screening screening) {
        Screening saved = screeningService.createScreening(screening);
        return ResponseEntity.created(URI.create("/api/v1/screenings/" + saved.getId())).body(saved);
    }
// tar bort en screeninng  (baserat på ID)
    @DeleteMapping("/{screeningId}")
    public ResponseEntity<Void> deleteScreening(@PathVariable Long screeningId) {
        screeningService.deleteScreening(screeningId);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/{screeningId}")
    public ResponseEntity<Screening> getScreeningById(@PathVariable Long screeningId) {
        return ResponseEntity.ok(
                screeningService.getScreeningById(screeningId)
        );
    }
    @PutMapping("/{screeningId}")
    public ResponseEntity<Screening> updateScreening(
            @PathVariable Long screeningId,
            @RequestBody Screening screening) {

        return ResponseEntity.ok(
                screeningService.updateScreening(screeningId, screening)
        );
    }
}