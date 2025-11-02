package com.ra.service;

import com.ra.model.dto.request.MovieDTO;
import com.ra.model.dto.response.DataResponse;
import com.ra.model.dto.response.PaginationResponse;
import com.ra.model.entity.Movie;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

public interface MovieService {
    ResponseEntity<DataResponse<PaginationResponse<Movie>>> getAllMovies(Pageable pageable);

    Movie getMovieById(Long id);

    ResponseEntity<DataResponse<?>> addMovie(MovieDTO movieDTO);

    ResponseEntity<DataResponse<?>> updateMovie(Long id, MovieDTO movieDTO);

    ResponseEntity<DataResponse<String>> deleteMovie(Long id);

}
