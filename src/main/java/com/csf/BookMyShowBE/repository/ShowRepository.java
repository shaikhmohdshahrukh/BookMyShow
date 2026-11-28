package com.csf.BookMyShowBE.repository;

import com.csf.BookMyShowBE.entity.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ShowRepository extends JpaRepository<Show, Long> {

    boolean existsByMovieIdAndTheatreIsAndStartAt(Long movieId, Long theaterId, LocalDateTime startAt);

//    @Query("select s from Show a join fetch s.movie m join fetch s.theatre t"+
//            "where s.active = true and m.active = true and t.city = :city"+
//            "and s.startAt >= :from and s.startAt <:to order by s.startAt")

    @Query("""
    SELECT s
    FROM Show s
    JOIN FETCH s.movie m
    JOIN FETCH s.theatre t
    WHERE s.active = true
      AND m.active = true
      AND t.city = :city
      AND s.startAt >= :from
      AND s.startAt < :to
    ORDER BY s.startAt
    """)

    List<Show> findActiveShow(String city, LocalDateTime from, LocalDateTime to);
}
