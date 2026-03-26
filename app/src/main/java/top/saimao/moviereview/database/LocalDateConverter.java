package top.saimao.moviereview.database;

import androidx.room.TypeConverter;

import java.time.LocalDate;

public class LocalDateConverter {
    @TypeConverter
    public long dateToLong(LocalDate date) {
        return date.toEpochDay();
    }

    @TypeConverter
    public LocalDate longToDate(long epochDay) {
        return LocalDate.ofEpochDay(epochDay);
    }
}
