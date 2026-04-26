package com.jafeth.cinemaapi.service;

import com.jafeth.cinemaapi.entity.Screening;
import com.jafeth.cinemaapi.exception.ResourceNotFoundException;
import com.jafeth.cinemaapi.repository.MovieRepository;
import com.jafeth.cinemaapi.repository.RoomRepository;
import com.jafeth.cinemaapi.repository.ScreeningRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ScreeningService {

    private static final Logger logger = LoggerFactory.getLogger(ScreeningService.class);

    private final ScreeningRepository screeningRepository;
    private final MovieRepository movieRepository;
    private final RoomRepository roomRepository;

    // Constructor injection
    public ScreeningService(ScreeningRepository screeningRepository,
                            MovieRepository movieRepository,
                            RoomRepository roomRepository) {
        this.screeningRepository = screeningRepository;
        this.movieRepository = movieRepository;
        this.roomRepository = roomRepository;
    }

    public List<Screening> getScreenings(Long movieId, LocalDate date) {
        if (movieId != null && date != null) {
            LocalDateTime start = date.atStartOfDay();
            LocalDateTime end = date.plusDays(1).atStartOfDay();
            return screeningRepository.findByMovieIdAndScreeningDateTimeBetween(movieId, start, end);
        }

        if (movieId != null) {
            return screeningRepository.findByMovieId(movieId);
        }

        if (date != null) {
            LocalDateTime start = date.atStartOfDay();
            LocalDateTime end = date.plusDays(1).atStartOfDay();
            return screeningRepository.findByScreeningDateTimeBetween(start, end);
        }

        return screeningRepository.findAll();
    }

    // Skapar ny filmvisning
    public Screening createScreening(Screening screening) {
        if (!movieRepository.existsById(screening.getMovieId())) {
            throw new ResourceNotFoundException("Movie not found with id " + screening.getMovieId());
        }
        if (!roomRepository.existsById(screening.getRoomId())) {
            throw new ResourceNotFoundException("Room not found with id " + screening.getRoomId());
        }

        Screening saved = screeningRepository.save(screening);
        logger.info("admin created screening {}", saved.getId());
        return saved;
    }

    // Tar bort visning
    public void deleteScreening(Long screeningId) {
        Screening screening = screeningRepository.findById(screeningId)
                .orElseThrow(() -> new ResourceNotFoundException("Screening not found with id " + screeningId));

        screeningRepository.delete(screening);
        logger.info("admin deleted screening {}", screeningId);
    }
    public Screening getScreeningById(Long screeningId) {
        return screeningRepository.findById(screeningId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Screening not found"));
    }

    // Uppdaterar en visning
    public Screening updateScreening(Long screeningId,
                                     Screening updated) {

        Screening existing = getScreeningById(screeningId);

        existing.setMovieId(updated.getMovieId());
        existing.setRoomId(updated.getRoomId());
        existing.setScreeningDateTime(updated.getScreeningDateTime());
        existing.setTicketPriceSek(updated.getTicketPriceSek());

        return screeningRepository.save(existing);
    }
}