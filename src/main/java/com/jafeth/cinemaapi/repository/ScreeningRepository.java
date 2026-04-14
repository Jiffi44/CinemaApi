package com.jafeth.cinemaapi.repository;

import com.jafeth.cinemaapi.entity.Screening;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ScreeningRepository extends JpaRepository<Screening, Long> {
    List<Screening> findByMovieId(Long movieId);
    List<Screening> findByMovieIdAndScreeningDateTimeBetween(Long movieId,
                                                             java.time.LocalDateTime start,
                                                             java.time.LocalDateTime end);
    List<Screening> findByScreeningDateTimeBetween(java.time.LocalDateTime start,
                                                   java.time.LocalDateTime end);
}