package com.csf.BookMyShowBE.service;

import com.csf.BookMyShowBE.dto.MovieResponse;
import com.csf.BookMyShowBE.dto.ShowResponse;
import com.csf.BookMyShowBE.dto.TheatreResponse;
import com.csf.BookMyShowBE.entity.Movie;
import com.csf.BookMyShowBE.entity.Show;
import com.csf.BookMyShowBE.repository.MovieRepository;
import com.csf.BookMyShowBE.repository.ShowRepository;
import com.csf.BookMyShowBE.repository.ShowSeatRepository;
import com.csf.BookMyShowBE.repository.TheatreRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CatalogService {

    private final MovieRepository movieRepository;
    private final TheatreRepository theatreRepository;
    private final ShowRepository showRepository;
    private final ShowSeatRepository showSeatRepository;

    public CatalogService(MovieRepository movieRepository, TheatreRepository theatreRepository, ShowRepository showRepository, ShowSeatRepository showSeatRepository) {
        this.movieRepository = movieRepository;
        this.theatreRepository = theatreRepository;
        this.showRepository = showRepository;
        this.showSeatRepository = showSeatRepository;
    }
    public List<MovieResponse> movies(){
        return  movieRepository.findByActiveTrueOrderByTitle().stream().map(MovieResponse::from).toList();
    }

    public List<TheatreResponse> theatres(String city){
        return theatreRepository.findByCityIgnoreCaseOrderByName(city).stream().map(TheatreResponse::from).toList();
    }

    public List<ShowResponse> shows(String city, LocalDate date){
        LocalDateTime from = date.atStartOfDay();
        return  showRepository.findActiveShow(city,from,from.plusDays(1)).stream().map(show -> ShowResponse.from(show, showSeatRepository.findAvailableLabels(show.getId()))).toList();
    }
}
