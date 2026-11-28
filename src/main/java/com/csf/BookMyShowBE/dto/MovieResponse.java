package com.csf.BookMyShowBE.dto;

import com.csf.BookMyShowBE.entity.Movie;

public record MovieResponse(Long id, String title, String language, String genre, Integer durationMinutes,

                            String certificate, String description, String posterUrl, String trailerUrl) {

    public static MovieResponse from(Movie movie){

        return new MovieResponse(movie.getId(), movie.getTitle(),movie.getLanguage(), movie.getGenre(),
                movie.getDurationMinutes(),movie.getCertificate(),movie.getCertificate(), movie.getPosterUrl(),
                movie.getTrailerUrl());
    }
}
