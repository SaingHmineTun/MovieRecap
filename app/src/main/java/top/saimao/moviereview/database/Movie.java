package top.saimao.moviereview.database;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity(tableName = "movies")
public class Movie implements Serializable {
    @PrimaryKey
    @NonNull
    private String id; // uuid
    private String title;
    private String description;
    private LocalDate releaseDate;
    private double imdbRating;
    private String director;
    private List<String> otherDirectors = new ArrayList<>();
    private List<String> casts = new ArrayList<>();
    private List<String> genres = new ArrayList<>(); // horror, romance, sci-fi
    private String posterUrl;
    private String recap;

    public Movie(@NonNull String id, String title, String description, LocalDate releaseDate, double imdbRating, String director, List<String> otherDirectors, List<String> casts, List<String> genres, String posterUrl, String recap) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.releaseDate = releaseDate;
        this.imdbRating = imdbRating;
        this.director = director;
        this.otherDirectors = otherDirectors;
        this.casts = casts;
        this.genres = genres;
        this.posterUrl = posterUrl;
        this.recap = recap;
    }

    public Movie() {
    }

    public String getRecap() {
        return recap;
    }

    public void setRecap(String recap) {
        this.recap = recap;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public double getImdbRating() {
        return imdbRating;
    }

    public void setImdbRating(double imdbRating) {
        this.imdbRating = imdbRating;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public List<String> getOtherDirectors() {
        return otherDirectors;
    }

    public void setOtherDirectors(List<String> otherDirectors) {
        this.otherDirectors = otherDirectors;
    }

    public List<String> getCasts() {
        return casts;
    }

    public void setCasts(List<String> casts) {
        this.casts = casts;
    }

    public List<String> getGenres() {
        return genres;
    }

    public void setGenres(List<String> genres) {
        this.genres = genres;
    }

    public String getPosterUrl() {
        return posterUrl;
    }

    public void setPosterUrl(String posterUrl) {
        this.posterUrl = posterUrl;
    }
}
