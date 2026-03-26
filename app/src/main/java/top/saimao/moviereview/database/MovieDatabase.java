package top.saimao.moviereview.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

@Database(entities = {Movie.class}, version = 1)
@TypeConverters({LocalDateConverter.class, ListConverter.class})
public abstract class MovieDatabase extends RoomDatabase {
    public abstract MovieDao getMovieDao();
    private static MovieDatabase instance;
    public static MovieDatabase getInstance(Context context) {
        if (instance == null) {
            // create an instance of MovieDatabase
            instance = Room.databaseBuilder(context, MovieDatabase.class, "movies")
                    .allowMainThreadQueries()
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return instance;
    }

}
