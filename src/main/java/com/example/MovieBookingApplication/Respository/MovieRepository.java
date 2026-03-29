package com.example.MovieBookingApplication.Respository;

import com.example.MovieBookingApplication.Entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    public Optional<List<Movie>> findByGenre(String genre);

    Optional<List<Movie>> findByLanguage(String language);

    Optional<Movie> findByName(String title);
}
