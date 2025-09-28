import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

public class Practicum1 {
    public static void main(String[] args) {
        // Таблицы для хранения рейтингов фильмов и фильмографии актёров
        HashMap<Actor, ArrayList<Movie>> filmography = new HashMap<>();
        HashMap<Movie, Double> ratings = new HashMap<>();

        Movie ivanVasilievichMovie = new Movie("Иван Васильевич меняет профессию", 1973);
        Movie gentlemenOfFortuneMovie = new Movie("Джентльмены удачи", 1971);
        Movie operationYMovie = new Movie("Операция «Ы» и другие приключения Шурика", 1965);
        ratings.put(ivanVasilievichMovie, 8.6);
        ratings.put(gentlemenOfFortuneMovie, 8.5);
        ratings.put(operationYMovie, 8.7);

        Actor aDemyanenko = new Actor("Александр", "Демьяненко");

        ArrayList<Movie> actorMovies = new ArrayList<>();
        actorMovies.add(ivanVasilievichMovie);
        actorMovies.add(operationYMovie);

        filmography.put(aDemyanenko, actorMovies);

        if (filmography.containsKey(new Actor("Александр", "Демьяненко"))) {
            ArrayList<Movie> foundMovies = filmography.get(new Actor("Александр", "Демьяненко"));
            System.out.println("В фильмографии актёра А. Демьяненко найдены следующие фильмы: ");
            for (Movie movie : foundMovies) {
                if (ratings.containsKey(new Movie(movie.title, movie.releaseYear))) {
                    double rating = ratings.get(movie);
                    System.out.println("Фильм " + movie.description() + " с рейтингом " + rating);
                } else {
                    System.out.println("Что-то пошло не так... Проверьте реализацию equals и hashCode в классе Movie.");
                }
            }
        } else {
            System.out.println("Что-то пошло не так... Проверьте реализацию equals и hashCode в классе Actor.");
        }
    }
}

class Actor {
    String firstName;
    String lastName;

    public Actor(String firstName, String lastName){
        this.firstName = firstName;
        this.lastName = lastName;
    }

    @Override
    public boolean equals(Object obj){
        if(this == obj){
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Actor other = (Actor) obj;
        if(firstName == null){
            if(other.firstName != null){
                return false;
            }
        } else {
            if(!firstName.equals(other.firstName)){
                return false;
            }
        }

        if(lastName == null){
            if(other.lastName != null){
                return false;
            }
        } else {
            if(!lastName.equals(other.lastName)){
                return false;
            }
        }
        return true;
    }

    @Override
    public int hashCode() {
        int result = 1;

        if (firstName != null) {
            result = result * 31 + firstName.hashCode();
        } else {
            result = result * 31;
        }

        if (lastName != null) {
            result = result * 31 + lastName.hashCode();
        } else {
            result = result * 31;
        }
        return result;
    }
}

class Movie {
    String title; // название фильма
    int releaseYear;
    public Movie(String title, int releaseYear){
        this.title = title;
        this.releaseYear = releaseYear;
    }
    public String description() { // метод для вывода описания фильма
        return '"' + title + "\" (" + releaseYear + " год)";
    }

    @Override
    public boolean equals(Object obj){
        if(this == obj){return true;}

        if (obj == null || getClass() != obj.getClass()) {return false;}
        Movie other = (Movie) obj;
        if(title == null){
            if(other.title != null){return false;}
        } else {
            if(!title.equals(other.title)){return false;}
        }

        if(releaseYear != other.releaseYear){return false;}
        return true;
    }

    @Override
    public int hashCode() {
        int result = 1;

        if (title != null) {
            result = result * 31 + title.hashCode();
        } else {
            result = result * 31;
        }

        result = result * 31 + releaseYear;
        return result;
    }
}