package com.moviemgmt;

import java.util.List;

public interface MovieDAO {

    void addMovie(Movie movie);

    void updateMovie(Movie movie);

    void deleteMovie(int id);

    Movie searchMovie(int id);

    List<Movie> displayAllMovies();
}