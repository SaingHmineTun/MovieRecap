package top.saimao.moviereview.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.List;

import top.saimao.moviereview.R;
import top.saimao.moviereview.database.Movie;
import top.saimao.moviereview.databinding.ItemMovieBinding;
import top.saimao.moviereview.utils.Utils;

/*
1. extends ViewHolder
2. extends Adapter
 */
public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {
    private List<Movie> movieList = new ArrayList<>();
    public void setMovieList(List<Movie> movieList) {
        this.movieList = movieList;
        this.notifyDataSetChanged();
    }

    public List<Movie> getMovieList() {
        return movieList;
    }

    public interface OnItemClickListener {
        void onItemClick(Movie movie);
    }

    private OnItemClickListener listener;
    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new MovieViewHolder(ItemMovieBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false));
    }

    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        Movie movie = movieList.get(position);
        holder.binding.tvTitle.setText(movie.getTitle());
        holder.binding.tvRating.setText("⭐ " + movie.getImdbRating());
        holder.binding.getRoot().setOnClickListener(v -> listener.onItemClick(movie));
//        Picasso.get()
//                .load(movie.getPosterUrl())
//                .placeholder(R.drawable.default_movie_poster)
//                .into(holder.binding.ivPoster);
        Utils.loadImageFromStorage(movie.getPosterUrl(), holder.binding.ivPoster);
    }

    public int getItemCount() {
        return movieList.size();
    }

    public class MovieViewHolder extends RecyclerView.ViewHolder {
        ItemMovieBinding binding;
        public MovieViewHolder(ItemMovieBinding binding) {
            super(binding.getRoot()); // first line in our constructor
            this.binding = binding;
        }
    }
}
