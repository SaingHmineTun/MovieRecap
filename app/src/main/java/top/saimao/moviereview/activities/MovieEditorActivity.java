package top.saimao.moviereview.activities;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.DatePicker;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.squareup.picasso.Picasso;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import top.saimao.moviereview.database.Movie;
import top.saimao.moviereview.database.MovieDao;
import top.saimao.moviereview.database.MovieDatabase;
import top.saimao.moviereview.databinding.ActivityMovieEditorBinding;
import top.saimao.moviereview.utils.Utils;

public class MovieEditorActivity extends AppCompatActivity {

    private ActivityMovieEditorBinding binding;
    // DAO
    private MovieDao movieDao;
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy");

    private Uri newlySelectedImageUri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMovieEditorBinding.inflate(getLayoutInflater());
        EdgeToEdge.enable(this);
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        movieDao = MovieDatabase.getInstance(this).getMovieDao();
        readDataFromIntent();
        initAction(); // initialize formatter
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {

        if (requestCode == 1 && resultCode == RESULT_OK && data.getData() != null) {
            newlySelectedImageUri = data.getData();
            Picasso.get()
                    .load(newlySelectedImageUri)
                    .into(binding.imgPoster);
        }

        super.onActivityResult(requestCode, resultCode, data);

    }

    // url => internal storage
    private String saveImageToStorage(Uri uri) {
        String fileName = "IMG_" + System.currentTimeMillis() + ".jpg";
        File file = new File(getFilesDir(), fileName);
        try (InputStream inputStream = getContentResolver().openInputStream(uri);
             OutputStream outputStream = new FileOutputStream(file)) {

            byte[] buf = new byte[1024];
            int len;
            while ((len = inputStream.read(buf)) > 0) {
                outputStream.write(buf, 0, len);
            }

            // Return the absolute path to save in Room
            return file.getAbsolutePath();

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    private void readDataFromIntent() {
        Intent it = getIntent();
        if (it.hasExtra("movie")) {
            // UPDATE
            Movie movie = (Movie) it.getSerializableExtra("movie");
            binding.btnSave.setTag(movie.getId());
            binding.etTitle.setText(movie.getTitle());
            binding.etImageUrl.setText(movie.getPosterUrl());
            binding.etDescription.setText(movie.getDescription());
            binding.etDirector.setText(movie.getDirector());
            binding.etRating.setText(String.valueOf(movie.getImdbRating()));
            binding.etRecap.setText(movie.getRecap());
            binding.etCast.setText(movie.getCasts().stream().reduce((s1, s2) -> s1 + ", " + s2).orElse(""));
            binding.etGenres.setText(movie.getGenres().stream().reduce((s1, s2) -> s1 + ", " + s2).orElse(""));
            binding.etReleaseDate.setText(formatter.format(movie.getReleaseDate()));
//            Picasso.get()
//                    .load(movie.getPosterUrl())
//                    .into(binding.imgPoster);
            Utils.loadImageFromStorage(movie.getPosterUrl(), binding.imgPoster);
            binding.btnSave.setText("Update");

        }
    }

    private void initAction() {
        binding.etReleaseDate.setOnClickListener(v -> {
            showDatePicker();
        });

        binding.etImageUrl.setOnClickListener(v -> {
            Intent it = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            it.setType("image/*");
            startActivityForResult(it, 1);
        });

        /*
        2 possible errors
         */
        binding.btnSave.setOnClickListener(v -> {
            saveMovie();
        });
    }

    private void saveMovie() {

        Movie movie = new Movie();
        movie.setId(UUID.randomUUID().toString());
//        movie.setPosterUrl(binding.etImageUrl.getText().toString());
        movie.setTitle(binding.etTitle.getText().toString());
        movie.setDescription(binding.etDescription.getText().toString());
        try {
            movie.setReleaseDate(LocalDate.parse(binding.etReleaseDate.getText().toString(), formatter));
        } catch (Exception e) {
            Toast.makeText(this, "Invalid date format!", Toast.LENGTH_SHORT).show();
            return;
        }
        movie.setRecap(binding.etRecap.getText().toString());

        try {
            movie.setImdbRating(Double.parseDouble(binding.etRating.getText().toString()));
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid number", Toast.LENGTH_SHORT).show();
            return;
        }
        movie.setCasts(List.of(binding.etCast.getText().toString().split(",")));
        movie.setGenres(List.of(binding.etGenres.getText().toString().split(",")));


        String director = binding.etDirector.getText().toString();
        if (!director.contains(",")) {
            // director + otherDirector
            movie.setDirector(binding.etDirector.getText().toString());
        } else {
            String[] directors = director.split(",");
            movie.setDirector(directors[0]);

            List<String> otherDirectors = new ArrayList<>();
            for (int i = 1; i < directors.length; i++) {
                otherDirectors.add(directors[i]);
            }
            movie.setOtherDirectors(otherDirectors);
        }

        if (binding.btnSave.getTag() != null) {
            // UPDATE
            String movieId = (String) binding.btnSave.getTag();
            movie.setId(movieId);
            if (newlySelectedImageUri == null) {
                movie.setPosterUrl(movie.getPosterUrl());
            } else {
                movie.setPosterUrl(saveImageToStorage(newlySelectedImageUri));
            }

            movieDao.updateMovie(movie);
        } else {
            // ADD
            if (newlySelectedImageUri != null) {
                movie.setPosterUrl(saveImageToStorage(newlySelectedImageUri));
            }
            movieDao.addMovie(movie);
        }
        Toast.makeText(this, binding.btnSave.getText() + " movie success!", Toast.LENGTH_SHORT).show();
        finish();
    }

    private void showDatePicker() {
        DatePickerDialog dpDialog = new DatePickerDialog(this);
        dpDialog.setOnDateSetListener((view, year, month, dayOfMonth) -> {
            LocalDate date = LocalDate.of(year, month + 1, dayOfMonth);
            binding.etReleaseDate.setText(formatter.format(date));
        });
        dpDialog.show();
    }
}