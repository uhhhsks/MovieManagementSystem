package com.moviemgmt;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MovieDAO dao = new MovieDAOImpl();

        int choice;

        do {

            System.out.println("\n========== MOVIE MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Movie");
            System.out.println("2. Update Movie");
            System.out.println("3. Delete Movie");
            System.out.println("4. Search Movie");
            System.out.println("5. Display All Movies");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

            case 1:

                Movie m1 = new Movie();

                System.out.print("Enter Movie ID: ");
                m1.setMovieId(sc.nextInt());
                sc.nextLine();

                System.out.print("Enter Movie Name: ");
                m1.setMovieName(sc.nextLine());

                System.out.print("Enter Genre: ");
                m1.setGenre(sc.nextLine());

                System.out.print("Enter Language: ");
                m1.setLanguage(sc.nextLine());

                System.out.print("Enter Rating: ");
                m1.setRating(sc.nextDouble());

                dao.addMovie(m1);

                break;

            case 2:

                Movie m2 = new Movie();

                System.out.print("Enter Movie ID to Update: ");
                m2.setMovieId(sc.nextInt());
                sc.nextLine();

                System.out.print("Enter Movie Name: ");
                m2.setMovieName(sc.nextLine());

                System.out.print("Enter Genre: ");
                m2.setGenre(sc.nextLine());

                System.out.print("Enter Language: ");
                m2.setLanguage(sc.nextLine());

                System.out.print("Enter Rating: ");
                m2.setRating(sc.nextDouble());

                dao.updateMovie(m2);

                break;

            case 3:

                System.out.print("Enter Movie ID to Delete: ");
                int deleteId = sc.nextInt();

                dao.deleteMovie(deleteId);

                break;

            case 4:

                System.out.print("Enter Movie ID to Search: ");
                int searchId = sc.nextInt();

                Movie movie = dao.searchMovie(searchId);

                if (movie != null) {

                    System.out.println("\nMovie Found");
                    System.out.println("--------------------------");
                    System.out.println("ID : " + movie.getMovieId());
                    System.out.println("Name : " + movie.getMovieName());
                    System.out.println("Genre : " + movie.getGenre());
                    System.out.println("Language : " + movie.getLanguage());
                    System.out.println("Rating : " + movie.getRating());

                } else {

                    System.out.println("Movie Not Found!");

                }

                break;

            case 5:

                List<Movie> list = dao.displayAllMovies();

                if (!list.isEmpty()) {

                    System.out.println("\n========== MOVIE LIST ==========");

                    for (Movie m : list) {

                        System.out.println(
                                m.getMovieId() + " | "
                                + m.getMovieName() + " | "
                                + m.getGenre() + " | "
                                + m.getLanguage() + " | "
                                + m.getRating());

                    }

                } else {

                    System.out.println("No Movies Found!");

                }

                break;

            case 6:

                System.out.println("Thank You!");

                break;

            default:

                System.out.println("Invalid Choice!");

            }

        } while (choice != 6);

        sc.close();

    }

}