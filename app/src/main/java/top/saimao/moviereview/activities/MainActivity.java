package top.saimao.moviereview.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Collections;
import java.util.List;

import top.saimao.moviereview.DummyData;
import top.saimao.moviereview.adapters.MovieAdapter;
import top.saimao.moviereview.database.Movie;
import top.saimao.moviereview.database.MovieDao;
import top.saimao.moviereview.database.MovieDatabase;
import top.saimao.moviereview.databinding.ActivityMainBinding;

/*
Room (SQLite)
- Text (String)
- Integer (int)
- Decimal (double)
-
 */

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private MovieAdapter adapter;
    private MovieDao dao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        EdgeToEdge.enable(this);
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        dao = MovieDatabase.getInstance(this).getMovieDao();
        initRecyclerView();
        initActions();
        // addSampleData();
    }


    void addSampleData() {
        for (Movie movie : DummyData.movieList) {
            dao.addMovie(movie);
        }
    }

    // First time launch = OnCreate => OnStart => OnResume => Running
    // Go to other activity => OnPause => OnStop
    // Return from other activity => OnResume => Running

    @Override
    protected void onResume() {
        super.onResume();
        loadDataFromDatabase();
    }


    private void loadDataFromDatabase() {
        List<Movie> movieList = dao.getAllMovies();
        Collections.reverse(movieList);
        adapter.setMovieList(movieList);
    }

    private void initActions() {
        binding.fabAddMovie.setOnClickListener(v -> {
            Intent it = new Intent(this, MovieEditorActivity.class);
            startActivity(it);
        });

        ItemTouchHelper slideToRemoveHelper = new ItemTouchHelper(new ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.RIGHT | ItemTouchHelper.LEFT) {
            @Override
            public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder target) {
                return false;
            }

            @Override
            public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                int currentPosition = viewHolder.getAbsoluteAdapterPosition();
                Movie movie = adapter.getMovieList().get(currentPosition);
                dao.deleteMovie(movie);
                loadDataFromDatabase();
                Toast.makeText(MainActivity.this, "Delete movie - " + movie.getTitle() + " successfully!", Toast.LENGTH_SHORT).show();
            }
        });
        slideToRemoveHelper.attachToRecyclerView(binding.rvMovies);
    }

    private void initRecyclerView() {
        adapter = new MovieAdapter();
        binding.rvMovies.setLayoutManager(new GridLayoutManager(this, 2));
        binding.rvMovies.setAdapter(adapter);
        adapter.setOnItemClickListener(movie -> {
            Intent it = new Intent(this, MovieDetailActivity.class);
            it.putExtra("movie", movie.getId());
            startActivity(it);
        });
    }
}