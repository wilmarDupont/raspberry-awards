package com.ptk.raspberryawards.repository;

import com.ptk.raspberryawards.domain.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface MovieRepository extends JpaRepository<Movie, UUID> {

    @Query("""
        SELECT m FROM Movie m
        JOIN FETCH m.producerSet
        WHERE m.winner = true
        ORDER BY m.year
    """)
    List<Movie> findWinnerList();
}
