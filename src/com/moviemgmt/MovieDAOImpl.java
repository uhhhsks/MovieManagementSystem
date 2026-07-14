package com.moviemgmt;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MovieDAOImpl implements MovieDAO {

    Connection con = DBConnection.getConnection();

    // Add Movie
    @Override
    public void addMovie(Movie movie) {

        try {

            String sql = "INSERT INTO movies VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, movie.getMovieId());
            ps.setString(2, movie.getMovieName());
            ps.setString(3, movie.getGenre());
            ps.setString(4, movie.getLanguage());
            ps.setDouble(5, movie.getRating());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Movie Added Successfully!");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // Update Movie
    @Override
    public void updateMovie(Movie movie) {

        try {

            String sql = "UPDATE movies SET movieName=?, genre=?, language=?, rating=? WHERE movieId=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, movie.getMovieName());
            ps.setString(2, movie.getGenre());
            ps.setString(3, movie.getLanguage());
            ps.setDouble(4, movie.getRating());
            ps.setInt(5, movie.getMovieId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Movie Updated Successfully!");
            } else {
                System.out.println("Movie Not Found!");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // Delete Movie
    @Override
    public void deleteMovie(int id) {

        try {

            String sql = "DELETE FROM movies WHERE movieId=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Movie Deleted Successfully!");
            } else {
                System.out.println("Movie Not Found!");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // Search Movie
    @Override
    public Movie searchMovie(int id) {

        Movie movie = null;

        try {

            String sql = "SELECT * FROM movies WHERE movieId=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                movie = new Movie();

                movie.setMovieId(rs.getInt("movieId"));
                movie.setMovieName(rs.getString("movieName"));
                movie.setGenre(rs.getString("genre"));
                movie.setLanguage(rs.getString("language"));
                movie.setRating(rs.getDouble("rating"));

            }

        } catch (Exception e) {
            System.out.println(e);
        }

        return movie;
    }

    // Display All Movies
    @Override
    public List<Movie> displayAllMovies() {

        List<Movie> list = new ArrayList<>();

        try {

            String sql = "SELECT * FROM movies";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Movie movie = new Movie();

                movie.setMovieId(rs.getInt("movieId"));
                movie.setMovieName(rs.getString("movieName"));
                movie.setGenre(rs.getString("genre"));
                movie.setLanguage(rs.getString("language"));
                movie.setRating(rs.getDouble("rating"));

                list.add(movie);
            }

        } catch (Exception e) {
            System.out.println(e);
        }

        return list;
    }
}