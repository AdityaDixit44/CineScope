import java.util.*;

class Movie {
    String name;
    String genre;
    double rating;

    Movie(String name, String genre, double rating) {
        this.name = name;
        this.genre = genre;
        this.rating = rating;
    }
}

public class CineScope {

    static ArrayList<Movie> allMovies = new ArrayList<>();
    static HashMap<String, ArrayList<Movie>> genreMap = new HashMap<>();

    public static void main(String[] args) {
        initializeMovies(); // Load movies
        mapMoviesByGenre(); // Map by genre

        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to CineScope :) Your Personal Movie Guide!");
        System.out.println(
                "Available genres: Sci-Fi, Action, Romance, Comedy, Horror, Animation, Fantasy, Mystery, Drama, Documentary");
        System.out.print("Enter your favorite genre: ");
        String genre = sc.nextLine();

        recommendMovies(genre);
        System.out.println("\n Sit back, relax, and enjoy your cinematic journey! ");
    }

    // Initialize all movies
    static void initializeMovies() {
        // Sci-Fi
        allMovies.add(new Movie("Inception", "Sci-Fi", 9.0));
        allMovies.add(new Movie("Interstellar", "Sci-Fi", 9.2));
        allMovies.add(new Movie("Avengers: Endgame", "Sci-Fi", 8.8));
        allMovies.add(new Movie("Koi… Mil Gaya", "Sci-Fi", 8.0));
        allMovies.add(new Movie("Ra.One", "Sci-Fi", 7.0));

        // Action
        allMovies.add(new Movie("John Wick", "Action", 8.5));
        allMovies.add(new Movie("Mission Impossible", "Action", 8.0));
        allMovies.add(new Movie("Extraction", "Action", 7.8));
        allMovies.add(new Movie("War", "Action", 8.0));
        allMovies.add(new Movie("Dhoom 3", "Action", 7.5));

        // Romance
        allMovies.add(new Movie("Titanic", "Romance", 9.0));
        allMovies.add(new Movie("La La Land", "Romance", 8.5));
        allMovies.add(new Movie("The Notebook", "Romance", 8.7));
        allMovies.add(new Movie("Dilwale", "Romance", 7.5));
        allMovies.add(new Movie("Yeh Jawaani Hai Deewani", "Romance", 8.0));

        // Comedy
        allMovies.add(new Movie("3 Idiots", "Comedy", 9.0));
        allMovies.add(new Movie("Chhichhore", "Comedy", 8.5));
        allMovies.add(new Movie("The Hangover", "Comedy", 8.0));
        allMovies.add(new Movie("Superbad", "Comedy", 7.5));
        allMovies.add(new Movie("Andaz Apna Apna", "Comedy", 8.2));

        // Horror
        allMovies.add(new Movie("The Conjuring", "Horror", 8.0));
        allMovies.add(new Movie("It", "Horror", 7.9));
        allMovies.add(new Movie("A Quiet Place", "Horror", 8.1));
        allMovies.add(new Movie("Bhool Bhulaiyaa", "Horror", 7.0));
        allMovies.add(new Movie("Stree", "Horror", 7.8));

        // Animation
        allMovies.add(new Movie("Toy Story", "Animation", 9.0));
        allMovies.add(new Movie("Finding Nemo", "Animation", 8.5));
        allMovies.add(new Movie("Coco", "Animation", 8.7));
        allMovies.add(new Movie("Chhota Bheem", "Animation", 7.0));
        allMovies.add(new Movie("Hanuman", "Animation", 7.2));

        // Fantasy
        allMovies.add(new Movie("Harry Potter", "Fantasy", 9.0));
        allMovies.add(new Movie("Lord of the Rings", "Fantasy", 9.1));
        allMovies.add(new Movie("Pans Labyrinth", "Fantasy", 8.2));
        allMovies.add(new Movie("Baahubali", "Fantasy", 8.5));
        allMovies.add(new Movie("Tumbbad", "Fantasy", 8.0));

        // Mystery/Thriller
        allMovies.add(new Movie("Sherlock Holmes", "Mystery", 8.0));
        allMovies.add(new Movie("Gone Girl", "Mystery", 8.1));
        allMovies.add(new Movie("Knives Out", "Mystery", 8.0));
        allMovies.add(new Movie("Drishyam", "Mystery", 8.2));
        allMovies.add(new Movie("Andhadhun", "Mystery", 8.4));

        // Drama
        allMovies.add(new Movie("The Pursuit of Happyness", "Drama", 8.5));
        allMovies.add(new Movie("Forrest Gump", "Drama", 9.0));
        allMovies.add(new Movie("The Shawshank Redemption", "Drama", 9.3));
        allMovies.add(new Movie("Taare Zameen Par", "Drama", 8.5));
        allMovies.add(new Movie("Kapoor & Sons", "Drama", 8.0));

        // Documentary
        allMovies.add(new Movie("Free Solo", "Documentary", 8.2));
        allMovies.add(new Movie("The Last Dance", "Documentary", 8.8));
        allMovies.add(new Movie("Planet Earth", "Documentary", 9.4));
        allMovies.add(new Movie("India: The Modi Years", "Documentary", 7.5));
        allMovies.add(new Movie("Katiyabaaz", "Documentary", 7.8));
    }

    // Map movies by genre
    static void mapMoviesByGenre() {
        for (Movie m : allMovies) {
            genreMap.putIfAbsent(m.genre, new ArrayList<>());
            genreMap.get(m.genre).add(m);
        }
    }

    // Recommend movies by genre
    static void recommendMovies(String genre) {
        ArrayList<Movie> movies = genreMap.get(genre);
        if (movies == null || movies.size() == 0) {
            System.out.println("Oops! No movies found for genre: " + genre);
            return;
        }

        // Sort by rating descending
        movies.sort((a, b) -> Double.compare(b.rating, a.rating));

        System.out.println("\n Recommended movies in " + genre + ":");
        for (Movie m : movies) {
            System.out.println("- " + m.name + " (" + m.rating + ")");
        }
    }
}
