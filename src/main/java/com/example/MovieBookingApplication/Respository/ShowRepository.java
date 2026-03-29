package com.example.MovieBookingApplication.Respository;

import com.example.MovieBookingApplication.Entity.Show;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ShowRepository extends JpaRepository<Show, Long> {
    Optional<List<Show>> findByMovieId(Long movieid);
    Optional<List<Show>> findByTheaterId(Long theaterid);
}

