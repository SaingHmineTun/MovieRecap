package top.saimao.moviereview.activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.squareup.picasso.Picasso;

import java.io.File;
import java.time.format.DateTimeFormatter;

import top.saimao.moviereview.R;
import top.saimao.moviereview.database.Movie;
import top.saimao.moviereview.database.MovieDao;
import top.saimao.moviereview.database.MovieDatabase;
import top.saimao.moviereview.databinding.ActivityMovieDetailBinding;
import top.saimao.moviereview.databinding.ActivityMovieEditorBinding;
import top.saimao.moviereview.utils.Utils;

public class MovieDetailActivity extends AppCompatActivity {

    private ActivityMovieDetailBinding binding;
    private Movie movie;
    private MovieDao dao;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMovieDetailBinding.inflate(getLayoutInflater());
        EdgeToEdge.enable(this);
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        dao = MovieDatabase.getInstance(this).getMovieDao();
        initActions();
    }

    /*
    launch = onCreate, onStart, onResume
    go to another activity = onPause, onStop
    re-launch = onRestart, onResume
     */
    @Override
    protected void onResume() {
        super.onResume();
        readMovieFromIntent();
        initView();

    }

    private void initActions() {
        binding.switchSpoiler.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                // SHOW recap
                binding.blurOverlay.setVisibility(View.GONE);
                binding.tvSpoilerLabel.setVisibility(View.GONE);
            } else {
                // HIDE recap
                binding.blurOverlay.setVisibility(View.VISIBLE);
                binding.tvSpoilerLabel.setVisibility(View.VISIBLE);
            }
        });

        binding.fabEditMovie.setOnClickListener(v -> {
            Intent it = new Intent(this, MovieEditorActivity.class);
            it.putExtra("movie", movie);
            startActivity(it);
        });

    }

    /*
    1. startActivityForResult
    2. Read from database
     */
    private void readMovieFromIntent() {
        String movieId = getIntent().getStringExtra("movie");
        movie = dao.getMovieById(movieId);

    }

    private void initView() {
        binding.tvTitle.setText(movie.getTitle());
        binding.tvRating.setText("⭐ " + movie.getImdbRating());
        binding.tvReleaseDate.setText("Release: " + DateTimeFormatter.ofPattern("yyyy-MM-dd").format(movie.getReleaseDate()));
        String director = movie.getDirector(); // "one"
        String otherDirectors = movie.getOtherDirectors().stream().reduce((s1, s2) -> s1 + ", " + s2).orElse("");
        if (!otherDirectors.isEmpty()) {
            director += ", " + otherDirectors;
        }
        binding.tvDirector.setText("Director: " + director);
        binding.tvCast.setText("Cast: " + movie.getCasts().stream().reduce((s1, s2) -> s1 + ", " + s2).orElse(""));
        binding.tvGenres.setText("Genres: " + movie.getGenres().stream().reduce((s1, s2) -> s1 + ", " + s2).orElse(""));
        binding.tvDescription.setText("Description: " + movie.getDescription());
        binding.tvRecap.setText(movie.getRecap());

//        Picasso.get()
//                .load(movie.getPosterUrl())
//                .placeholder(R.drawable.default_movie_poster)
//                .into(binding.imgPoster);

        Utils.loadImageFromStorage(movie.getPosterUrl(), binding.imgPoster);


    }
}