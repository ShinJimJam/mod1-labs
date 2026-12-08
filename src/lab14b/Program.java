package lab14b;

import java.util.*;
import java.util.stream.Collectors;

public class Program {
    public static void main(String[] args) {

        List<Movie> movies = Arrays.asList(
                new Movie("Inception", "Sci-Fi", 8.8, 2010),
                new Movie("Interstellar", "Sci-Fi", 8.6, 2014),
                new Movie("The Dark Knight", "Action", 9.0, 2008),
                new Movie("Tenet", "Sci-Fi", 7.5, 2020),
                new Movie("The Prestige", "Drama", 8.5, 2006),
                new Movie("Memento", "Thriller", 8.4, 2000),
                new Movie("Dunkirk", "War", 7.9, 2017)
        );

        System.out.println("Sci-Fi movies sorted by rating:");

        movies.stream()
                .filter(movie -> movie.getGenre().equalsIgnoreCase("Sci-Fi"))
                .sorted((movie1, movie2) ->
                        Double.compare(movie2.getRating(), movie1.getRating()))
                .forEach(System.out::println);

        double averageRating = movies.stream()
                .filter(movie -> movie.getYear() > 2010)
                .mapToDouble(Movie::getRating)
                .average()
                .orElse(0.0);

        System.out.println("\nAverage rating of movies released after 2010: "
                + averageRating);

        Map<String, List<Movie>> moviesByGenre = movies.stream()
                .collect(Collectors.groupingBy(Movie::getGenre));

        System.out.println("\nMovies grouped by genre:");

        moviesByGenre.forEach((genre, movieList) -> {
            System.out.println(genre + ":");
            movieList.forEach(movie ->
                    System.out.println("  " + movie.getTitle()));
        });

        Map<String, Optional<Movie>> highestRatedByGenre = movies.stream()
                .collect(Collectors.groupingBy(
                        Movie::getGenre,
                        Collectors.maxBy(
                                Comparator.comparingDouble(Movie::getRating)
                        )
                ));

        System.out.println("\nHighest-rated movie in each genre:");

        highestRatedByGenre.forEach((genre, movie) ->
                System.out.println(genre + ": " + movie.orElse(null))
        );

        long highlyRatedCount = movies.stream()
                .filter(movie -> movie.getRating() > 8.0)
                .count();

        System.out.println("\nNumber of movies rated above 8.0: "
                + highlyRatedCount);

        String movieTitles = movies.stream()
                .map(Movie::getTitle)
                .sorted()
                .collect(Collectors.joining(", "));

        System.out.println("\nMovie titles alphabetically:");
        System.out.println(movieTitles);

        IntSummaryStatistics yearStats = movies.stream()
                .mapToInt(Movie::getYear)
                .summaryStatistics();

        System.out.println("\nMovie release year statistics:");
        System.out.println("Count: " + yearStats.getCount());
        System.out.println("Minimum year: " + yearStats.getMin());
        System.out.println("Maximum year: " + yearStats.getMax());
        System.out.println("Average year: " + yearStats.getAverage());
    }
}
