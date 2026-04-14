package com.jafeth.cinemaapi.repository;

import com.jafeth.cinemaapi.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}